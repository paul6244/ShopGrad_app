package com.example.shopgrad.model

object SampleData {
    val categories = listOf(
        Category(
            id = "electronics",
            name = "Electronics",
            image = "https://images.unsplash.com/photo-1550009158-9ebf69173e03?w=500&h=300&fit=crop&q=80",
            description = "Latest gadgets, laptops, smartphones, and tech accessories",
            itemCount = 23
        ),
        Category(
            id = "fashion",
            name = "Fashion",
            image = "https://images.unsplash.com/photo-1445205170230-053b83016050?w=500&h=300&fit=crop&q=80",
            description = "Trendy clothing, footwear, accessories, and outdoor wear",
            itemCount = 16
        ),
        Category(
            id = "home",
            name = "Home",
            image = "https://images.unsplash.com/photo-1513694203232-719a280e022f?w=500&h=300&fit=crop&q=80",
            description = "Furniture, modern home decor, appliances, and stationery",
            itemCount = 20
        ),
        Category(
            id = "fitness",
            name = "Fitness",
            image = "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?w=500&h=300&fit=crop&q=80",
            description = "Workout gear, gym equipment, and athletic apparel",
            itemCount = 18
        ),
        Category(
            id = "beauty",
            name = "Beauty",
            image = "https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=500&h=300&fit=crop&q=80",
            description = "Premium skincare, cosmetics, and self-care essentials",
            itemCount = 8
        ),
        Category(
            id = "books",
            name = "Books",
            image = "https://images.unsplash.com/photo-1495446815901-a7297e633e8d?w=500&h=300&fit=crop&q=80",
            description = "Bestsellers, magazines, design books, and educational reads",
            itemCount = 7
        )
    )

    val products = listOf(
        // Electronics / Smartphones & Laptops
        Product(
            id = 108,
            name = "Samsung Galaxy S24 Ultra",
            price = 12000.0,
            originalPrice = 13500.0,
            image = "https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Titanium frame, Galaxy AI features, 200MP camera, Snapdragon 8 Gen 3 for Galaxy, and integrated S-Pen stylus.",
            rating = 4.9f,
            reviewsCount = 284
        ),
        Product(
            id = 106,
            name = "Oppo Find X6 Pro",
            price = 6800.0,
            originalPrice = 7200.0,
            image = "https://images.unsplash.com/photo-1592899677977-9c10ca588bbd?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Hasselblad camera system with 1-inch sensor, 100W SuperVOOC fast charging, and vibrant 120Hz AMOLED display.",
            rating = 4.7f,
            reviewsCount = 92
        ),
        Product(
            id = 109,
            name = "MacBook Air M3",
            price = 16000.0,
            originalPrice = 17500.0,
            image = "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Strikingly thin design, blazing fast M3 chip, up to 18 hours of battery life, Liquid Retina display, and MagSafe charging.",
            rating = 5.0f,
            reviewsCount = 310
        ),
        Product(
            id = 110,
            name = "HP Spectre x360",
            price = 15200.0,
            originalPrice = 16000.0,
            image = "https://images.unsplash.com/photo-1588872657578-7efd1f1555ed?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "2-in-1 convertible laptop, Intel Core Ultra 7 processor, 3K OLED touch display with 120Hz refresh, and premium aluminum chassis.",
            rating = 4.8f,
            reviewsCount = 145
        ),
        Product(
            id = 111,
            name = "Dell XPS 15",
            price = 17500.0,
            originalPrice = 18900.0,
            image = "https://images.unsplash.com/photo-1593642632823-8f785ba67e45?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "High-performance creator laptop with InfinityEdge 4K OLED display, NVIDIA GeForce RTX 4060 graphics, and precision-cut carbon fiber palm rest.",
            rating = 4.7f,
            reviewsCount = 88
        ),
        Product(
            id = 112,
            name = "Sony WH-1000XM5 Wireless Headphones",
            price = 3800.0,
            originalPrice = 4200.0,
            image = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Industry-leading noise cancellation with 8 microphones, 30-hour battery life, ultra-comfortable lightweight design, and crystal-clear hands-free calling.",
            rating = 4.9f,
            reviewsCount = 412
        ),

        // Home
        Product(
            id = 61,
            name = "Ceramic Art Vase",
            price = 85.0,
            originalPrice = 110.0,
            image = "https://images.unsplash.com/photo-1578500494198-246f612d3b3d?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Handcrafted modern ceramic decorative vase, textured white finish suitable for dried flowers or floral displays.",
            rating = 4.6f,
            reviewsCount = 38
        ),
        Product(
            id = 65,
            name = "Minimalist Storage Box",
            price = 35.0,
            image = "https://images.unsplash.com/photo-1595428774223-ef52624120d2?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Stackable organization container made from durable eco-friendly materials with secure wooden lid.",
            rating = 4.5f,
            reviewsCount = 57
        ),
        Product(
            id = 66,
            name = "Woven Laundry Basket",
            price = 40.0,
            image = "https://images.unsplash.com/photo-1616486338812-3dadae4b4ace?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Natural cotton rope hamper with dual reinforced handles, collapsible design for bedroom or laundry room.",
            rating = 4.8f,
            reviewsCount = 64
        ),
        Product(
            id = 67,
            name = "Steam Iron",
            price = 75.0,
            originalPrice = 90.0,
            image = "https://images.unsplash.com/photo-1585771724684-38269d6639fd?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Precision non-stick ceramic soleplate, continuous burst steam output, anti-drip system, and auto-shutoff safety.",
            rating = 4.4f,
            reviewsCount = 29
        ),
        Product(
            id = 37,
            name = "Artisan Eraser & Stationery Set",
            price = 8.0,
            image = "https://images.unsplash.com/photo-1583485088034-697b5bc54ccd?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Dust-free precision erasers and sketching tools in a compact organizer case.",
            rating = 4.9f,
            reviewsCount = 19
        ),
        Product(
            id = 40,
            name = "Heavy Duty Tape Dispenser",
            price = 12.0,
            image = "https://images.unsplash.com/photo-1586075010923-2dd4570fb338?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Weighted non-skid base desktop tape dispenser with sharp stainless steel cutting blade.",
            rating = 4.7f,
            reviewsCount = 44
        ),
        Product(
            id = 100,
            name = "Weatherproof Camping Tent",
            price = 350.0,
            originalPrice = 420.0,
            image = "https://images.unsplash.com/photo-1504280390367-361c6d9f38f4?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "4-person instant setup tent, waterproof rainfly, reinforced seams, and mesh ventilation windows.",
            rating = 4.8f,
            reviewsCount = 105
        ),

        // Fitness
        Product(
            id = 88,
            name = "Anti-Burst Exercise Ball",
            price = 45.0,
            image = "https://images.unsplash.com/photo-1518611012118-696072aa579a?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Heavy duty 65cm stability ball with quick pump, non-slip textured surface for pilates and yoga core workouts.",
            rating = 4.7f,
            reviewsCount = 81
        ),
        Product(
            id = 91,
            name = "Weighted Medicine Ball (6kg)",
            price = 35.0,
            image = "https://images.unsplash.com/photo-1584735935682-2f2b69dff9d2?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Textured rubber grip slam ball for high-intensity strength, endurance, and functional athletic conditioning.",
            rating = 4.8f,
            reviewsCount = 53
        ),
        Product(
            id = 92,
            name = "Multi-Grip Pull-up Bar",
            price = 120.0,
            image = "https://images.unsplash.com/photo-1540497077202-7c8a3999166f?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Doorway mount chin-up and pull-up bar with foam grips for upper body sculpting and home workouts.",
            rating = 4.6f,
            reviewsCount = 97
        ),
        Product(
            id = 94,
            name = "Heavy Leather Punching Bag",
            price = 180.0,
            originalPrice = 220.0,
            image = "https://images.unsplash.com/photo-1549719386-74dfcbf7dbed?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Durable synthetic leather boxing punching bag with steel swivel hanging chain for kickboxing training.",
            rating = 4.9f,
            reviewsCount = 62
        ),
        Product(
            id = 95,
            name = "Pro Carbon Tennis Racket",
            price = 220.0,
            image = "https://images.unsplash.com/photo-1622279457486-62dcc4a431d6?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Lightweight graphite composite frame, pre-strung with high-tension strings for explosive spin and control.",
            rating = 4.8f,
            reviewsCount = 37
        ),
        Product(
            id = 96,
            name = "Official Match Basketball",
            price = 65.0,
            image = "https://images.unsplash.com/photo-1546519638-68e109498ffc?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Indoor/outdoor composite leather basketball with deep channels for superior touch, grip, and bounce.",
            rating = 4.9f,
            reviewsCount = 119
        ),
        Product(
            id = 97,
            name = "FIFA Standard Soccer Ball",
            price = 55.0,
            image = "https://images.unsplash.com/photo-1579952363873-27f3bade9f55?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Thermally bonded seamless surface for more predictable trajectory, better touch, and low water uptake.",
            rating = 4.7f,
            reviewsCount = 76
        ),

        // Fashion
        Product(
            id = 99,
            name = "All-Terrain Hiking Boots",
            price = 380.0,
            originalPrice = 450.0,
            image = "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Waterproof nubuck leather upper, Vibram traction outsole, cushioned EVA midsole for backcountry trekking.",
            rating = 4.9f,
            reviewsCount = 143
        ),
        Product(
            id = 101,
            name = "Classic Cotton Trench Coat",
            price = 450.0,
            image = "https://images.unsplash.com/photo-1539571696357-5a69c17a67c6?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Double-breasted timeless silhouette, water-repellent gabardine fabric with adjustable waist belt.",
            rating = 4.8f,
            reviewsCount = 67
        ),

        // Beauty
        Product(
            id = 102,
            name = "Hydrating Rose Facial Serum",
            price = 65.0,
            image = "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?w=500&h=500&fit=crop&q=80",
            category = "beauty",
            description = "Infused with pure rosewater, hyaluronic acid, and vitamin C for a luminous, deeply nourished glow.",
            rating = 4.9f,
            reviewsCount = 89
        ),

        // Books
        Product(
            id = 103,
            name = "The Design of Everyday Things",
            price = 28.0,
            image = "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=500&h=500&fit=crop&q=80",
            category = "books",
            description = "Essential reading on human-centered design, usability, and cognitive psychology by Don Norman.",
            rating = 5.0f,
            reviewsCount = 340
        ),

        // Additional Electronics
        Product(
            id = 113,
            name = "iPad Air 11-inch (M2)",
            price = 8500.0,
            originalPrice = 9200.0,
            image = "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Ultra-thin 11-inch Liquid Retina display, M2 chip, Apple Pencil Pro support, and all-day battery life.",
            rating = 4.8f,
            reviewsCount = 198
        ),
        Product(
            id = 114,
            name = "Samsung Galaxy Watch6",
            price = 2200.0,
            originalPrice = 2600.0,
            image = "https://images.unsplash.com/photo-1546868871-7041f2a55e12?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Advanced sleep coaching, body composition analysis, sapphire crystal display, and GPS built-in.",
            rating = 4.6f,
            reviewsCount = 156
        ),
        Product(
            id = 115,
            name = "Sony WF-1000XM5 Earbuds",
            price = 2400.0,
            originalPrice = 2800.0,
            image = "https://images.unsplash.com/photo-1590658268037-6bf12165a8df?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "True wireless noise cancelling earbuds with 8-hour battery, crystal clear calls, and multipoint connect.",
            rating = 4.8f,
            reviewsCount = 267
        ),
        Product(
            id = 116,
            name = "Anker PowerCore 20000 Power Bank",
            price = 450.0,
            originalPrice = 550.0,
            image = "https://images.unsplash.com/photo-1609091839311-d5365f9ff1c5?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "22.5W fast charging portable charger with 20000mAh capacity — enough for 4-5 full phone charges.",
            rating = 4.7f,
            reviewsCount = 203
        ),
        Product(
            id = 117,
            name = "Logitech MX Master 3S Mouse",
            price = 680.0,
            image = "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Ergonomic wireless mouse with 8000 DPI sensor, quiet clicks, and multi-device Easy-Switch support.",
            rating = 4.9f,
            reviewsCount = 341
        ),

        // Additional Fashion
        Product(
            id = 118,
            name = "AirFlex Running Sneakers",
            price = 520.0,
            originalPrice = 640.0,
            image = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Featherlight knit sneakers with responsive foam midsole, breathable mesh upper, and durable rubber outsole.",
            rating = 4.7f,
            reviewsCount = 178
        ),
        Product(
            id = 119,
            name = "Urban Explorer Backpack",
            price = 280.0,
            image = "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Water-resistant 25L laptop backpack with padded compartment, hidden anti-theft pocket, and luggage strap.",
            rating = 4.8f,
            reviewsCount = 94
        ),
        Product(
            id = 120,
            name = "Polarized Aviator Sunglasses",
            price = 160.0,
            originalPrice = 220.0,
            image = "https://images.unsplash.com/photo-1572635196237-14b3f281503f?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Classic metal-frame aviators with polarized UV400 lenses and spring-hinge temples for all-day comfort.",
            rating = 4.5f,
            reviewsCount = 61
        ),
        Product(
            id = 121,
            name = "Essential Cotton Tee (3-Pack)",
            price = 95.0,
            image = "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Pre-shrunk heavyweight cotton crew-neck tees in black, white, and navy — built to last wash after wash.",
            rating = 4.6f,
            reviewsCount = 227
        ),

        // Additional Home
        Product(
            id = 122,
            name = "Nordic Desk Lamp",
            price = 140.0,
            originalPrice = 180.0,
            image = "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Dimmable LED desk lamp with warm-to-cool color temperature, touch controls, and USB charging port.",
            rating = 4.7f,
            reviewsCount = 83
        ),
        Product(
            id = 123,
            name = "Granite Cookware Set (10pc)",
            price = 680.0,
            originalPrice = 850.0,
            image = "https://images.unsplash.com/photo-1584990347449-a2d4c2c044e6?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Non-toxic granite-derived nonstick coating, induction compatible, oven safe to 260°C, dishwasher friendly.",
            rating = 4.8f,
            reviewsCount = 156
        ),
        Product(
            id = 124,
            name = "Egyptian Cotton Bed Sheets (Queen)",
            price = 320.0,
            image = "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "100% long-staple cotton percale weave, 400 thread count, fitted + flat + 2 pillowcases — hotel luxury feel.",
            rating = 4.9f,
            reviewsCount = 74
        ),
        Product(
            id = 125,
            name = "Minimalist Wall Clock",
            price = 85.0,
            image = "https://images.unsplash.com/photo-1563861826100-9cb868fdbe1c?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Silent sweep quartz wall clock with matte black frame and oversized numerals — fits any modern interior.",
            rating = 4.6f,
            reviewsCount = 42
        ),

        // Additional Fitness
        Product(
            id = 126,
            name = "ProGrip Yoga Mat (6mm)",
            price = 120.0,
            originalPrice = 160.0,
            image = "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Extra-thick 6mm TPE mat with alignment lines, sweat-resistant surface, and carrying strap included.",
            rating = 4.8f,
            reviewsCount = 189
        ),
        Product(
            id = 127,
            name = "Adjustable Dumbbell Set (20kg)",
            price = 750.0,
            image = "https://images.unsplash.com/photo-1638536532686-d610adfc8e5c?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Spin-lock dumbbells with rubber hex heads — 2×10kg, knurled chrome handles for secure grip.",
            rating = 4.7f,
            reviewsCount = 65
        ),
        Product(
            id = 128,
            name = "Resistance Bands Set (5pc)",
            price = 85.0,
            image = "https://images.unsplash.com/photo-1599058917212-d750089bc07e?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Five stackable latex bands (light to XXL) with door anchor, handles, and ankle straps for full-body training.",
            rating = 4.6f,
            reviewsCount = 134
        ),
        Product(
            id = 129,
            name = "Insulated Sports Bottle (750ml)",
            price = 55.0,
            image = "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Double-wall vacuum insulation keeps drinks cold 24h or hot 12h, leak-proof flip lid, BPA-free.",
            rating = 4.8f,
            reviewsCount = 298
        ),

        // Additional Beauty
        Product(
            id = 130,
            name = "Vitamin C Moisturizer SPF30",
            price = 95.0,
            image = "https://images.unsplash.com/photo-1556228578-8c89e6adf883?w=500&h=500&fit=crop&q=80",
            category = "beauty",
            description = "Daily moisturizer with stabilized vitamin C, niacinamide, and broad-spectrum SPF30 protection.",
            rating = 4.7f,
            reviewsCount = 112
        ),
        Product(
            id = 131,
            name = "Shea Butter Body Lotion",
            price = 45.0,
            image = "https://images.unsplash.com/photo-1571781926291-c477ebfd024b?w=500&h=500&fit=crop&q=80",
            category = "beauty",
            description = "48-hour deep hydration with raw shea butter, cocoa butter, and vitamin E — non-greasy fast absorb.",
            rating = 4.8f,
            reviewsCount = 86
        ),

        // Additional Books
        Product(
            id = 132,
            name = "Atomic Habits",
            price = 32.0,
            originalPrice = 42.0,
            image = "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=500&h=500&fit=crop&q=80",
            category = "books",
            description = "James Clear's bestselling guide to building good habits and breaking bad ones through tiny changes.",
            rating = 4.9f,
            reviewsCount = 512
        ),
        Product(
            id = 133,
            name = "Rich Dad Poor Dad",
            price = 26.0,
            image = "https://images.unsplash.com/photo-1589829085413-56de8ae18c73?w=500&h=500&fit=crop&q=80",
            category = "books",
            description = "Robert Kiyosaki's classic on financial literacy, assets vs liabilities, and building wealth mindset.",
            rating = 4.7f,
            reviewsCount = 689
        ),

        // More Electronics
        Product(
            id = 134,
            name = "Google Pixel 8 Pro",
            price = 9500.0,
            originalPrice = 10500.0,
            image = "https://images.unsplash.com/photo-1598327105666-5b89351aff97?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Tensor G3 chip, best-in-class computational photography, 7 years of OS updates, and built-in VPN.",
            rating = 4.8f,
            reviewsCount = 176
        ),
        Product(
            id = 135,
            name = "Nintendo Switch OLED",
            price = 2200.0,
            image = "https://images.unsplash.com/photo-1578303512597-81e6cc155b3e?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "7-inch OLED screen, 64GB storage, dock with wired LAN port, and playable handheld or on TV.",
            rating = 4.9f,
            reviewsCount = 423
        ),
        Product(
            id = 136,
            name = "iPad Pro 11-inch (M4)",
            price = 12000.0,
            image = "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=500&h=600&fit=crop&q=80",
            category = "electronics",
            description = "Ultra-thin OLED tandem display, M4 chip, Thunderbolt 4, and Apple Pencil Pro with squeeze gesture.",
            rating = 4.9f,
            reviewsCount = 98
        ),
        Product(
            id = 137,
            name = "Bose QuietComfort Ultra Headphones",
            price = 4200.0,
            originalPrice = 4800.0,
            image = "https://images.unsplash.com/photo-1583394838336-acd977736f90?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Immersive spatial audio, world-class noise cancellation, 24-hour battery, and premium comfort.",
            rating = 4.8f,
            reviewsCount = 231
        ),
        Product(
            id = 138,
            name = "USB-C Hub 7-in-1",
            price = 180.0,
            image = "https://images.unsplash.com/photo-1625723044792-44de16ccb4e9?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "HDMI 4K@60Hz, 100W PD passthrough, SD/microSD slots, USB 3.0 ports — one cable for everything.",
            rating = 4.6f,
            reviewsCount = 154
        ),
        Product(
            id = 139,
            name = "PlayStation 5 Console",
            price = 6500.0,
            originalPrice = 7200.0,
            image = "https://images.unsplash.com/photo-1606813907291-d86efa9b94db?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "4K gaming at up to 120fps, ultra-fast SSD, DualSense haptic feedback, and ray tracing.",
            rating = 4.9f,
            reviewsCount = 367
        ),

        // More Fashion
        Product(
            id = 140,
            name = "Canvas Low-Top Sneakers",
            price = 240.0,
            image = "https://images.unsplash.com/photo-1549298916-b41d501d3772?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Classic vulcanized rubber sole canvas sneakers in versatile white — goes with everything.",
            rating = 4.7f,
            reviewsCount = 143
        ),
        Product(
            id = 141,
            name = "Slim-Fit Denim Jeans",
            price = 180.0,
            originalPrice = 240.0,
            image = "https://images.unsplash.com/photo-1542272604-787c3835535d?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Stretch denim with tapered leg, mid-rise waist, and deep indigo wash that molds to your shape.",
            rating = 4.6f,
            reviewsCount = 97
        ),
        Product(
            id = 142,
            name = "Leather Cardholder Wallet",
            price = 120.0,
            image = "https://images.unsplash.com/photo-1627123424574-724758594e93?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Full-grain vegetable-tanned leather bifold with 6 card slots and RFID blocking layer.",
            rating = 4.8f,
            reviewsCount = 118
        ),
        Product(
            id = 143,
            name = "Puffer Jacket (Navy)",
            price = 380.0,
            originalPrice = 480.0,
            image = "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Lightweight down-alternative fill, water-resistant shell, packs into its own pocket — ideal for travel.",
            rating = 4.7f,
            reviewsCount = 85
        ),
        Product(
            id = 144,
            name = "Wool Beanie Hat",
            price = 45.0,
            image = "https://images.unsplash.com/photo-1576871337622-98d48d1cf531?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Chunky knit acrylic beanie with folded cuff — keeps you warm in Harmattan season.",
            rating = 4.5f,
            reviewsCount = 59
        ),

        // More Home
        Product(
            id = 145,
            name = "Aroma Diffuser & Humidifier",
            price = 160.0,
            image = "https://images.unsplash.com/photo-1602928321679-560bb453f190?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "300ml ultrasonic diffuser with 7-color LED, auto shut-off, and whisper-quiet operation.",
            rating = 4.7f,
            reviewsCount = 172
        ),
        Product(
            id = 146,
            name = "Cast Iron Skillet (30cm)",
            price = 420.0,
            image = "https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Pre-seasoned heavy cast iron pan — sears, fries, bakes, and lasts generations with proper care.",
            rating = 4.9f,
            reviewsCount = 264
        ),
        Product(
            id = 147,
            name = "Throw Pillow Set (4pc)",
            price = 95.0,
            originalPrice = 140.0,
            image = "https://images.unsplash.com/photo-1584100936595-c0654b55a2e2?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Velvet accent cushions with hidden zippers and removable covers — earthy tones for sofas and beds.",
            rating = 4.6f,
            reviewsCount = 67
        ),
        Product(
            id = 148,
            name = "LED Fairy Lights (10m)",
            price = 75.0,
            image = "https://images.unsplash.com/photo-1513201099705-a9746e1e201f?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Warm white copper-wire fairy lights, USB powered, 8 lighting modes, IP44 water-resistant for indoor/outdoor.",
            rating = 4.5f,
            reviewsCount = 198
        ),

        // More Fitness
        Product(
            id = 149,
            name = "Adjustable Jump Rope",
            price = 35.0,
            image = "https://images.unsplash.com/photo-1599058917212-d750089bc07e?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Ball-bearing speed rope with memory-foam handles and adjustable cable — burns 10+ calories/minute.",
            rating = 4.6f,
            reviewsCount = 91
        ),
        Product(
            id = 150,
            name = "Foam Roller Muscle Recovery",
            price = 65.0,
            originalPrice = 90.0,
            image = "https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "High-density EPP foam roller for myofascial release — relieves muscle soreness after training.",
            rating = 4.7f,
            reviewsCount = 128
        ),
        Product(
            id = 151,
            name = "Adjustable Weight Bench",
            price = 1200.0,
            image = "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "7 back positions, 300kg capacity, foldable frame with wheels — full gym in your living room.",
            rating = 4.8f,
            reviewsCount = 47
        ),

        // More Beauty
        Product(
            id = 152,
            name = "Charcoal Face Mask (10pk)",
            price = 55.0,
            image = "https://images.unsplash.com/photo-1596755389378-c31d21fd1273?w=500&h=500&fit=crop&q=80",
            category = "beauty",
            description = "Deep-pore cleansing sheet masks with activated charcoal and tea tree — draw out impurities in 15 min.",
            rating = 4.5f,
            reviewsCount = 76
        ),
        Product(
            id = 153,
            name = "Aloe Vera Gel (Soothing)",
            price = 38.0,
            image = "https://images.unsplash.com/photo-1608571423902-eed4a5ad8108?w=500&h=500&fit=crop&q=80",
            category = "beauty",
            description = "99% pure organic aloe vera gel for sunburn, dryness, and irritation — fragrance-free and non-sticky.",
            rating = 4.8f,
            reviewsCount = 203
        ),

        // More Books
        Product(
            id = 154,
            name = "The Psychology of Money",
            price = 30.0,
            image = "https://images.unsplash.com/photo-1550399105-c4db5fb85c18?w=500&h=500&fit=crop&q=80",
            category = "books",
            description = "Morgan Housel's timeless lessons on wealth, behavior, and the surprising role luck plays in money.",
            rating = 4.9f,
            reviewsCount = 445
        ),
        Product(
            id = 155,
            name = "Ikigai: The Japanese Secret",
            price = 24.0,
            image = "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=500&h=500&fit=crop&q=80",
            category = "books",
            description = "Héctor García's exploration of finding purpose through the intersection of passion, mission, vocation, and profession.",
            rating = 4.8f,
            reviewsCount = 367
        ),

        // Electronics (batch 3)
        Product(
            id = 156,
            name = "Xiaomi Redmi Note 13 Pro",
            price = 3200.0,
            originalPrice = 3800.0,
            image = "https://images.unsplash.com/photo-1598327105666-5b89351aff97?w=500&h=600&fit=crop&q=80",
            category = "electronics",
            description = "200MP camera, 120W HyperCharge (full charge in 19 min), curved AMOLED display — flagship features at mid-range price.",
            rating = 4.6f,
            reviewsCount = 189
        ),
        Product(
            id = 157,
            name = "Apple Watch Series 9",
            price = 4800.0,
            image = "https://images.unsplash.com/photo-1546868871-7041f2a55e12?w=500&h=600&fit=crop&q=80",
            category = "electronics",
            description = "Double tap gesture, precision finding for iPhone, advanced health sensors, and always-on Retina display.",
            rating = 4.8f,
            reviewsCount = 274
        ),
        Product(
            id = 158,
            name = "JBL Charge 5 Speaker",
            price = 950.0,
            originalPrice = 1200.0,
            image = "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Portable waterproof Bluetooth speaker with 20-hour playtime, dual bass radiators, and powerbank function.",
            rating = 4.7f,
            reviewsCount = 312
        ),
        Product(
            id = 159,
            name = "Logitech K380 Multi-Device Keyboard",
            price = 420.0,
            image = "https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Compact wireless keyboard with easy-switch between 3 devices, long battery life, and quiet typing.",
            rating = 4.6f,
            reviewsCount = 87
        ),
        Product(
            id = 160,
            name = "Canon EOS R50 Camera",
            price = 6500.0,
            originalPrice = 7200.0,
            image = "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f?w=500&h=500&fit=crop&q=80",
            category = "electronics",
            description = "Mirrorless camera with 24MP APS-C sensor, 4K video, vari-angle touchscreen, and fast Dual Pixel AF.",
            rating = 4.8f,
            reviewsCount = 64
        ),
        Product(
            id = 161,
            name = "Nintendo Switch Lite",
            price = 1500.0,
            image = "https://images.unsplash.com/photo-1578303512597-81e6cc155b3e?w=500&h=600&fit=crop&q=80",
            category = "electronics",
            description = "Compact handheld-only console with built-in controls, 5.5-inch screen, and huge game library.",
            rating = 4.7f,
            reviewsCount = 289
        ),

        // Fashion (batch 3)
        Product(
            id = 162,
            name = "Wool Overcoat (Camel)",
            price = 750.0,
            originalPrice = 950.0,
            image = "https://images.unsplash.com/photo-1591047139829-d91aecb6caea?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Double-faced wool blend overcoat with notched lapel, flap pockets, and tailored drape — winter essential.",
            rating = 4.8f,
            reviewsCount = 52
        ),
        Product(
            id = 163,
            name = "Cotton Polo Shirt",
            price = 85.0,
            image = "https://images.unsplash.com/photo-1625910513413-4fcf855bdca7?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Breathable piqué cotton polo with ribbed collar and self-fabric buttons — smart casual staple.",
            rating = 4.5f,
            reviewsCount = 134
        ),
        Product(
            id = 164,
            name = "Canvas Weekender Bag",
            price = 260.0,
            image = "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=500&h=600&fit=crop&q=80",
            category = "fashion",
            description = "Waxed canvas duffel with leather trims, shoulder strap, and boots compartment — cabin-size friendly.",
            rating = 4.6f,
            reviewsCount = 71
        ),
        Product(
            id = 165,
            name = "Running Shorts (2-pack)",
            price = 110.0,
            originalPrice = 150.0,
            image = "https://images.unsplash.com/photo-1591195853828-11db59a44f6b?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Lightweight quick-dry running shorts with liner, zip pocket, and reflective details — built for speed.",
            rating = 4.7f,
            reviewsCount = 168
        ),
        Product(
            id = 166,
            name = "Stainless Steel Watch",
            price = 550.0,
            image = "https://images.unsplash.com/photo-1524592094714-0f0654e20314?w=500&h=500&fit=crop&q=80",
            category = "fashion",
            description = "Minimalist analog watch with sapphire glass, Japanese quartz movement, and quick-release mesh band.",
            rating = 4.8f,
            reviewsCount = 93
        ),

        // Home (batch 3)
        Product(
            id = 167,
            name = "Memory Foam Pillow (2-pack)",
            price = 130.0,
            originalPrice = 180.0,
            image = "https://images.unsplash.com/photo-1584100936595-c0654b55a2e2?w=500&h=600&fit=crop&q=80",
            category = "home",
            description = "Cooling gel-infused memory foam pillows with removable washable covers — side/back sleeper friendly.",
            rating = 4.6f,
            reviewsCount = 145
        ),
        Product(
            id = 168,
            name = "Espresso Coffee Maker",
            price = 890.0,
            image = "https://images.unsplash.com/photo-1517914309068-f45f828b5524?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "15-bar pump espresso machine with steam wand, cup warmer, and 1.5L removable water tank.",
            rating = 4.7f,
            reviewsCount = 58
        ),
        Product(
            id = 169,
            name = "Ceramic Dinner Set (16pc)",
            price = 480.0,
            image = "https://images.unsplash.com/photo-1610701596007-11502861dcfa?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Stoneware dinnerware set for 4 — dinner plates, bowls, mugs, and serving platter in matte white.",
            rating = 4.8f,
            reviewsCount = 82
        ),
        Product(
            id = 170,
            name = "Bamboo Cutting Board Set",
            price = 75.0,
            image = "https://images.unsplash.com/photo-1610701596007-11502861dcfa?w=500&h=500&fit=crop&q=80&sat=-40",
            category = "home",
            description = "Set of 3 organic bamboo boards with juice grooves and non-slip rubber feet — knife-friendly surface.",
            rating = 4.6f,
            reviewsCount = 117
        ),
        Product(
            id = 171,
            name = "Robot Vacuum Cleaner",
            price = 2200.0,
            originalPrice = 2800.0,
            image = "https://images.unsplash.com/photo-1558317374-067fb5f30001?w=500&h=500&fit=crop&q=80",
            category = "home",
            description = "Smart LiDAR navigation, 3000Pa suction, self-charging, app control — cleans while you relax.",
            rating = 4.7f,
            reviewsCount = 196
        ),

        // Fitness (batch 3)
        Product(
            id = 172,
            name = "Cycling Gloves (Gel Pad)",
            price = 65.0,
            image = "https://images.unsplash.com/photo-1606107557195-0e29a4b5b4aa?w=500&h=500&fit=crop&q=80",
            category = "fitness",
            description = "Breathable cycling gloves with gel padding, touchscreen-compatible fingertips, and wrist strap.",
            rating = 4.5f,
            reviewsCount = 74
        ),
        Product(
            id = 173,
            name = "Boxing Hand Wraps (4.5m)",
            price = 28.0,
            image = "https://images.unsplash.com/photo-1549719386-74dfcbf7dbed?w=500&h=600&fit=crop&q=80",
            category = "fitness",
            description = "Semi-elastic cotton hand wraps with Velcro closure — protects wrists and knuckles during bag work.",
            rating = 4.6f,
            reviewsCount = 68
        ),
        Product(
            id = 174,
            name = "Stationary Exercise Bike",
            price = 1800.0,
            image = "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=500&h=600&fit=crop&q=80",
            category = "fitness",
            description = "Magnetic resistance indoor bike with digital display, 8 resistance levels, and heart rate monitor.",
            rating = 4.7f,
            reviewsCount = 41
        ),
        Product(
            id = 175,
            name = "Kettlebell 16kg",
            price = 220.0,
            image = "https://images.unsplash.com/photo-1638536532686-d610adfc8e5c?w=500&h=600&fit=crop&q=80",
            category = "fitness",
            description = "Powder-coated cast iron kettlebell with wide flat base — swings, squats, presses, and carries.",
            rating = 4.8f,
            reviewsCount = 89
        ),

        // Beauty (batch 3)
        Product(
            id = 176,
            name = "Sunscreen SPF50 PA++++",
            price = 48.0,
            image = "https://images.unsplash.com/photo-1556228578-8c89e6adf883?w=500&h=500&fit=crop&q=80",
            category = "beauty",
            description = "Invisible broad-spectrum sunscreen, water-resistant 80min, no white cast — suitable under makeup.",
            rating = 4.8f,
            reviewsCount = 245
        ),
        Product(
            id = 177,
            name = "Coconut Hair Oil",
            price = 35.0,
            image = "https://images.unsplash.com/photo-1608571423902-eed4a5ad8108?w=500&h=500&fit=crop&q=80",
            category = "beauty",
            description = "Cold-pressed virgin coconut oil for hair and scalp — reduces frizz, adds shine, and strengthens strands.",
            rating = 4.6f,
            reviewsCount = 178
        ),
        Product(
            id = 178,
            name = "Makeup Brush Set (12pc)",
            price = 85.0,
            originalPrice = 130.0,
            image = "https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=500&h=500&fit=crop&q=80",
            category = "beauty",
            description = "Synthetic vegan brushes with travel case — foundation, powder, eye shadow, and blending essentials.",
            rating = 4.7f,
            reviewsCount = 134
        ),

        // Books (batch 3)
        Product(
            id = 179,
            name = "The Lean Startup",
            price = 28.0,
            image = "https://images.unsplash.com/photo-1543002588-bfa74002ed7e?w=500&h=500&fit=crop&q=80",
            category = "books",
            description = "Eric Ries on building startups through validated learning, rapid experimentation, and MVPs.",
            rating = 4.6f,
            reviewsCount = 298
        ),
        Product(
            id = 180,
            name = "Can't Hurt Me",
            price = 25.0,
            image = "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=500&h=500&fit=crop&q=80&sat=-30",
            category = "books",
            description = "David Goggins' memoir on overcoming trauma and self-doubt through extreme discipline.",
            rating = 4.9f,
            reviewsCount = 521
        )
    )
}
