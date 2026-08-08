package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.dao.SafetyDao
import com.example.data.model.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        Product::class,
        InquiryItem::class,
        QuotationRequest::class,
        CompanyService::class,
        CompanyInfo::class
    ],
    version = 1,
    exportSchema = false
)
abstract class SafetyDatabase : RoomDatabase() {

    abstract fun safetyDao(): SafetyDao

    companion object {
        @Volatile
        private var INSTANCE: SafetyDatabase? = null

        fun getDatabase(context: Context): SafetyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SafetyDatabase::class.java,
                    "basit_safety_db"
                )
                .fallbackToDestructiveMigration()
                .addCallback(DatabaseCallback(context))
                .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback(private val context: Context) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateDatabase(database.safetyDao())
                    }
                }
            }
        }

        suspend fun populateDatabase(dao: SafetyDao) {
            // Seed Company Info
            dao.updateCompanyInfo(
                CompanyInfo(
                    id = 1,
                    name = "Basit Safety Solutions",
                    tagline = "Your Trusted Fire & Safety Partner",
                    phone = "03218444798",
                    whatsapp = "03218444798",
                    website = "www.basitsafetysolutions.com",
                    location = "Lahore, Pakistan",
                    brandMessage = "Protecting Lives • Securing Workplaces • Building Trust"
                )
            )

            // Seed Initial Products
            val initialProducts = listOf(
                // --- Category 1: Fire Fighting Equipment ---
                Product(
                    name = "ABC Dry Powder Fire Extinguisher 6KG",
                    category = "Fire Fighting Equipment",
                    brand = "BSS Shield / NAFFCO",
                    productCode = "BSS-FE-ABC6KG",
                    shortDescription = "High efficiency multi-purpose dry chemical powder fire extinguisher for Class A, B & C fires.",
                    fullDescription = "Designed for commercial, industrial and residential fire protection. Stored pressure type filled with high grade mono-ammonium phosphate ABC powder. Premium brass valve with pressure gauge and heavy duty discharge hose.",
                    specifications = "• Capacity: 6 KG\n• Fire Rating: 34A / 183B / C\n• Cylinder Material: High tensile St12 Steel\n• Working Pressure: 14 Bar at 20°C\n• Test Pressure: 27 Bar\n• Discharge Range: 4-6 Meters\n• Temperature Range: -30°C to +60°C",
                    applications = "Offices, Commercial Factories, Warehouses, Fuel Stations, Textile Mills, Residential Buildings",
                    availability = "In Stock",
                    certification = "CE Certified / UL Listed / Civil Defence Approved",
                    isFeatured = true,
                    price = "Request Price"
                ),
                Product(
                    name = "CO2 Fire Extinguisher 5KG Aluminium",
                    category = "Fire Fighting Equipment",
                    brand = "BSS Shield",
                    productCode = "BSS-FE-CO2-5KG",
                    shortDescription = "Clean agent carbon dioxide fire extinguisher ideal for electrical rooms and sensitive electronics.",
                    fullDescription = "Leaves zero residue after discharge. Specifically engineered to extinguish Class B flammable liquid fires and energized electrical equipment without damaging delicate circuit boards or machinery.",
                    specifications = "• Capacity: 5 KG\n• Extinguishing Agent: Clean Carbon Dioxide (CO2 Gas)\n• Cylinder: Seamless Lightweight Alloy Cylinder\n• Working Pressure: 150 Bar\n• Discharge Horn: Frost-free insulated nozzle horn\n• Fire Rating: 89B",
                    applications = "IT Server Rooms, Transformer Bays, Control Panels, Laboratories, Telecom Switching Rooms",
                    availability = "In Stock",
                    certification = "BS EN3 Approved / ISO 9001",
                    isFeatured = true,
                    price = "Request Price"
                ),
                Product(
                    name = "Automatic Fire Hose Reel Set 30 Meters",
                    category = "Fire Fighting Equipment",
                    brand = "BSS Heavy Duty",
                    productCode = "BSS-FHR-30M",
                    shortDescription = "Wall-mounted swinging type automatic water fire hose reel for continuous water supply.",
                    fullDescription = "Includes 30m high-grade red reinforced PVC hose with brass jet/spray nozzle. Automatic valve opens water flow upon reel rotation.",
                    specifications = "• Hose Length: 30 Meters (1 inch / 19mm diameter)\n• Mounting: Swinging Arm Wall Mount\n• Reel Disc Material: Cold Rolled Steel with Epoxy Powder Coating\n• Working Pressure: 12 Bar\n• Burst Pressure: 42 Bar",
                    applications = "High-Rise Buildings, Shopping Malls, Hospitals, Educational Institutes, Industrial Garages",
                    availability = "In Stock",
                    certification = "EN 671-1 Certified",
                    isFeatured = false,
                    price = "Request Price"
                ),
                Product(
                    name = "Heavy Duty Fire Blanket 1.8m x 1.8m",
                    category = "Fire Fighting Equipment",
                    brand = "BSS Safety",
                    productCode = "BSS-FB-1818",
                    shortDescription = "Flame retardant woven fiberglass blanket for rapid kitchen and personal fire smothering.",
                    fullDescription = "Flexible quick-release pouch blanket that starves fires of oxygen. Completely re-usable or disposable emergency fire defense.",
                    specifications = "• Dimensions: 1.8m x 1.8m (6ft x 6ft)\n• Material: 100% Woven Fiberglass Fabric\n• Temperature Resistance: Up to 550°C\n• Quick Pull Tapes for instantaneous deployment",
                    applications = "Commercial Kitchens, Hotels, Welding Workspaces, School Labs, Household Kitchens",
                    availability = "In Stock",
                    certification = "EN 1869:1997 Compliant",
                    isFeatured = false,
                    price = "Request Price"
                ),

                // --- Category 2: Fire Alarm & Detection Systems ---
                Product(
                    name = "Addressable Optical Smoke Detector",
                    category = "Fire Alarm & Detection Systems",
                    brand = "Honeywell / BSS Alarm",
                    productCode = "BSS-FA-SD100",
                    shortDescription = "High sensitivity micro-processor controlled optical smoke sensor with 360-degree LED indicator.",
                    fullDescription = "Uses photoelectric sensing technology to detect slow smoldering fires rapidly. Built-in drift compensation and digital noise filter to reduce false alarms in dusty industrial environments.",
                    specifications = "• Operating Voltage: 15-32V DC\n• Sensing Principle: Optical Light Scattering\n• Alarm Current: 3.5mA at 24V DC\n• Operating Temp: -10°C to +50°C\n• Coverage Area: Up to 100 sq meters",
                    applications = "Corporate Offices, Hotels, Data Centers, Pharmaceuticals, Textile Manufacturing",
                    availability = "In Stock",
                    certification = "LPCB Approved / UL Listed",
                    isFeatured = true,
                    price = "Request Price"
                ),
                Product(
                    name = "Fire Alarm Control Panel 4-Zone Conventional",
                    category = "Fire Alarm & Detection Systems",
                    brand = "BSS Command",
                    productCode = "BSS-FACP-04Z",
                    shortDescription = "Microcontroller-based 4 zone fire detection master panel with standby battery backup.",
                    fullDescription = "Supports up to 32 detectors per zone with fault monitoring, siren output control, battery charger circuit, and keylock protection.",
                    specifications = "• Zones: 4 Independent Fire Zones\n• Max Detectors per Zone: 32 Units\n• Mains Supply: 220V AC 50Hz\n• Battery Backup: 2x 12V 7Ah Sealed Lead Acid\n• Enclosure: IP30 Vandal Resistant Metal Box",
                    applications = "Commercial Plazas, Warehouses, Medium Factories, Apartment Complexes",
                    availability = "In Stock",
                    certification = "EN54-2 & EN54-4 Approved",
                    isFeatured = true,
                    price = "Request Price"
                ),
                Product(
                    name = "Manual Call Point Break Glass Unit",
                    category = "Fire Alarm & Detection Systems",
                    brand = "BSS Alert",
                    productCode = "BSS-FA-MCP",
                    shortDescription = "Red surface mounted manual emergency pull/break glass trigger station.",
                    fullDescription = "Resettable element with key test facility. Bright red high impact ABS housing suitable for indoor and semi-outdoor installation.",
                    specifications = "• Contact Rating: 30V DC 2A\n• Operating Temp: -20°C to +70°C\n• Resettable plastic element or breakable glass option",
                    applications = "Building Corridors, Exit Doors, Emergency Escapes, Factory Floors",
                    availability = "In Stock",
                    certification = "CE / LPCB Certified",
                    isFeatured = false,
                    price = "Request Price"
                ),

                // --- Category 3: PPE & Safety Gear ---
                Product(
                    name = "Industrial Vented Safety Helmet / Hard Hat",
                    category = "PPE & Safety Gear",
                    brand = "BSS Tough / 3M",
                    productCode = "BSS-PPE-HH01",
                    shortDescription = "High density polyethylene (HDPE) shell hard hat with 6-point ratchet suspension.",
                    fullDescription = "Provides superior top impact protection for construction and industrial workers. Breathable top vents prevent heat build-up. Comfortable sweatband included.",
                    specifications = "• Shell Material: High Density Polyethylene (HDPE)\n• Suspension: 6-Point Adjustable Ratchet Knob\n• Electrical Insulation: Type 1 Class C\n• Weight: 380 grams\n• Colors: Yellow, White, Blue, Red",
                    applications = "Construction Sites, Steel Mills, Oil & Gas Refineries, Civil Engineering",
                    availability = "In Stock",
                    certification = "ANSI Z89.1 / EN 397 Approved",
                    isFeatured = true,
                    price = "Request Price"
                ),
                Product(
                    name = "Heavy Duty Split Leather Welding Gloves 16 Inch",
                    category = "PPE & Safety Gear",
                    brand = "BSS ProGlove",
                    productCode = "BSS-PPE-WG16",
                    shortDescription = "Premium cowhide split leather heat & flame resistant long gauntlet gloves.",
                    fullDescription = "Lined with soft cotton fleece for comfortable thermal protection during MIG, TIG, and ARC welding operations. Reinforced thumb seam and Kevlar stitching.",
                    specifications = "• Length: 16 Inches (40 cm)\n• Outer Material: Premium Grade Cowhide Split Leather\n• Stitching: Flame Retardant Kevlar Thread\n• Heat Resistance: Contact heat up to 350°C",
                    applications = "Heavy Fabrication, Steel Welding, Smelting, Foundry Operations, Metal Cutting",
                    availability = "In Stock",
                    certification = "EN 407 (413X4X) / EN 388 (4124X)",
                    isFeatured = false,
                    price = "Request Price"
                ),
                Product(
                    name = "Full Body Safety Harness with Double Lanyard & Shock Absorber",
                    category = "PPE & Safety Gear",
                    brand = "BSS FallPro",
                    productCode = "BSS-PPE-SBH02",
                    shortDescription = "Ergonomic fall arrest harness with dorsal D-ring and 1.8m twin scaffolding hook lanyard.",
                    fullDescription = "Designed for high-altitude workers. High-tenacity polyester webbing with forged alloy steel quick-connect buckles and integrated energy absorber packet.",
                    specifications = "• Webbing Width: 45mm Polyester (Break strength >23kN)\n• Lanyard: 1.8m Double Rope with Shock Absorber & 2x Scaffolding Hooks\n• User Capacity: Up to 140 KG\n• Fully adjustable shoulder, thigh and chest straps",
                    applications = "Scaffolding, Tower Crane Maintenance, Roof Work, Telecommunication Mast Servicing",
                    availability = "In Stock",
                    certification = "EN 361 & EN 355 Certified",
                    isFeatured = true,
                    price = "Request Price"
                ),

                // --- Category 4: Road Safety Products ---
                Product(
                    name = "Flexible PVC Traffic Safety Cone 750mm",
                    category = "Road Safety Products",
                    brand = "BSS RoadWay",
                    productCode = "BSS-RS-TC75",
                    shortDescription = "High visibility bright orange flexible PVC cone with heavy rubber base and reflective sleeve.",
                    fullDescription = "Durable 100% PVC construction resists weather damage and rebounds instantly after vehicle impact. High intensity prism reflective collar ensures night-time visibility.",
                    specifications = "• Height: 750 mm (30 Inches)\n• Base Size: 380mm x 380mm Heavy Recycled Rubber\n• Weight: 3.2 KG\n• Reflective Sleeve: 6 Inch High Prismatic Class 1 Collar",
                    applications = "Road Maintenance, Traffic Control, Parking Lots, Highway Construction, Airport Runways",
                    availability = "In Stock",
                    certification = "ISO 9001 / Highway Traffic Standard",
                    isFeatured = true,
                    price = "Request Price"
                ),
                Product(
                    name = "Heavy Duty Outdoor Convex Mirror 800mm",
                    category = "Road Safety Products",
                    brand = "BSS RoadWay",
                    productCode = "BSS-RS-CM80",
                    shortDescription = "Unbreakable polycarbonate wide angle blind-spot convex security mirror with sun visor hood.",
                    fullDescription = "Eliminates dangerous blind corners in parking structures and narrow roads. Weatherproof orange ABS backing frame with heavy duty pole mounting bracket included.",
                    specifications = "• Diameter: 800 mm (32 Inches)\n• Lens Material: Impact Resistant Optical Polycarbonate\n• Backing: High Density Orange ABS Plastic\n• Viewing Distance: Up to 30 Meters",
                    applications = "Factory Gates, Parking Garages, Warehouse Aisle Intersections, Sharp Curves",
                    availability = "In Stock",
                    certification = "CE Approved Safety Hardware",
                    isFeatured = false,
                    price = "Request Price"
                ),
                Product(
                    name = "Heavy Duty Rubber Speed Hump 1 Meter Section",
                    category = "Road Safety Products",
                    brand = "BSS RoadWay",
                    productCode = "BSS-RS-SH1M",
                    shortDescription = "Modular black and yellow vulcanized rubber traffic calming speed ramp.",
                    fullDescription = "High load capacity speed bump designed to force vehicles to slow down safely. Embedded bright yellow rubber chevrons and glass bead reflectors.",
                    specifications = "• Dimensions: 1000mm x 350mm x 50mm\n• Material: High Grade Vulcanized Recycled Rubber\n• Load Capacity: 40 Tons Truck Axle\n• Mounting: 4 Pre-drilled anchor bolt holes per section",
                    applications = "School Entrances, Factory Gates, Residential Societies, Toll Plazas",
                    availability = "In Stock",
                    certification = "Heavy Vehicle Grade Certified",
                    isFeatured = false,
                    price = "Request Price"
                ),

                // --- Category 5: Industrial Safety Equipment ---
                Product(
                    name = "Wall Mounted Emergency Eyewash & Shower Station",
                    category = "Industrial Safety Equipment",
                    brand = "BSS AquaSafe",
                    productCode = "BSS-IS-EW01",
                    shortDescription = "Stainless steel combination emergency eyewash fountain for chemical splashes.",
                    fullDescription = "Hands-free push plate and foot pedal operation. Delivers aerated, non-injurious water stream to flush eyes and face instantly during hazardous chemical exposure.",
                    specifications = "• Bowl & Pipe Material: 304 Stainless Steel\n• Water Inlet: 1/2 inch IPS\n• Water Flow Rate: 12 Liters/Min at 2.4 Bar\n• Activation: Push Handle / Foot Treadle",
                    applications = "Chemical Processing Plants, Battery Charging Rooms, Electroplating Shops, Laboratories",
                    availability = "In Stock",
                    certification = "ANSI Z358.1-2014 Compliant",
                    isFeatured = true,
                    price = "Request Price"
                ),
                Product(
                    name = "Multi-Gas Detector 4-in-1 (LEL, O2, CO, H2S)",
                    category = "Industrial Safety Equipment",
                    brand = "BSS GasGuard / Honeywell",
                    productCode = "BSS-IS-GD41",
                    shortDescription = "Portable rechargeable personal 4-gas monitor with audio, visual & vibration alarms.",
                    fullDescription = "Simultaneously measures combustible gases (%LEL), Oxygen (O2), Carbon Monoxide (CO), and Hydrogen Sulfide (H2S) in confined spaces.",
                    specifications = "• Gases Monitored: LEL (0-100%), O2 (0-30% v/v), CO (0-1000 ppm), H2S (0-100 ppm)\n• Alarm Type: 95dB Audible, Bright LED Strobe, Internal Vibration Motor\n• IP Rating: IP67 Dust & Water Proof\n• Battery Life: 18 Hours continuous operation",
                    applications = "Sewer Maintenance, Confined Space Entry, Oil Refineries, Underground Mining",
                    availability = "In Stock",
                    certification = "ATEX / IECEx / UL Intrinsic Safety Certified",
                    isFeatured = true,
                    price = "Request Price"
                ),
                Product(
                    name = "Aluminized Fire Proximity Heat Suit",
                    category = "Industrial Safety Equipment",
                    brand = "BSS PyroGuard",
                    productCode = "BSS-IS-APS01",
                    shortDescription = "Multi-layer radiant heat reflective suit with hood, coat, pants, boots & gloves.",
                    fullDescription = "Constructed with aluminized aramid outer fabric that reflects up to 95% of radiant heat. Engineered for intense thermal exposure near industrial kilns and foundry furnaces.",
                    specifications = "• Outer Shell: Dual-mirror Aluminized Aramid Fabric\n• Radiant Heat Protection: Up to 1000°C\n• Set Includes: Hood with golden reflective visor, Coat, Trousers, Overshoes, 5-finger Mittens",
                    applications = "Foundries, Glass Manufacturing, Kiln Servicing, Aircraft Fire Crash Rescue",
                    availability = "Available on Order",
                    certification = "EN 11612 / NFPA 1971 Certified",
                    isFeatured = false,
                    price = "Request Price"
                )
            )

            dao.insertProducts(initialProducts)

            // Seed Company Services
            val initialServices = listOf(
                CompanyService(
                    title = "Fire Fighting Equipment",
                    description = "Supply, refilling, testing, and maintenance of all types of fire extinguishers, hose reels, and hydrants.",
                    iconName = "LocalFireDepartment",
                    isConfiguredByAdmin = true
                ),
                CompanyService(
                    title = "Fire Alarm Systems",
                    description = "Turnkey design, supply, and installation of conventional and addressable fire alarm systems.",
                    iconName = "NotificationsActive",
                    isConfiguredByAdmin = true
                ),
                CompanyService(
                    title = "PPE & Safety Equipment",
                    description = "Complete range of certified personal protective equipment for head, eye, hand, body, and fall protection.",
                    iconName = "Shield",
                    isConfiguredByAdmin = true
                ),
                CompanyService(
                    title = "Road Safety Products",
                    description = "High quality traffic cones, convex mirrors, speed humps, road studs, and barricades for site traffic management.",
                    iconName = "Traffic",
                    isConfiguredByAdmin = true
                ),
                CompanyService(
                    title = "Industrial Safety Solutions",
                    description = "Emergency eyewash, gas detection monitors, chemical safety spill kits, and hazard isolation hardware.",
                    iconName = "PrecisionManufacturing",
                    isConfiguredByAdmin = true
                ),
                CompanyService(
                    title = "Fire Safety System Installation",
                    description = "Professional engineering installation of sprinkler networks, FM200 suppression, and alarm loops for factories.",
                    iconName = "Engineering",
                    isConfiguredByAdmin = true
                ),
                CompanyService(
                    title = "Safety Equipment Support",
                    description = "Annual Maintenance Contracts (AMC), safety audits, staff equipment training, and technical advisory.",
                    iconName = "SupportAgent",
                    isConfiguredByAdmin = true
                )
            )

            dao.insertServices(initialServices)
        }
    }
}
