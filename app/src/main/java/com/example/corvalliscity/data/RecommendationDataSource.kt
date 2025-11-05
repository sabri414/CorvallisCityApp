/*
Name: Sabri Abounozha
abounozs@oregonstate.edu / Oregon State University
CS 492 / Mobile Software Development
 */
package com.example.corvalliscity.data

import com.example.corvalliscity.model.Category
import com.example.corvalliscity.model.Recommendation
import com.example.corvalliscity.R

object RecommendationDataSource {

    // List of categories
    val categories = listOf(
        Category("Coffee Shops", R.drawable.coffee),
        Category("Restaurants", R.drawable.restaurant),
        Category("Parks", R.drawable.park)
    )

    val recommendations = listOf(
        // Coffee Shops
        Recommendation(
            name = "Imagine Coffee Co.",
            address = "5460 SW Philomath Blvd, Corvallis, OR 97333",
            description = "An indie coffee shop with a quaint, intimate atmosphere featuring frequent community events. This place is grand. Great place to meet friends with lots of seating and friendly staff. Super drinks and tasty baked good and simple breakfast and lunch fare. Great break from the chain coffee shops. Original artwork on the walls for sale and a nook where you can get supplies to do a little art yourselves. There are music events there too",
            imageResource = R.drawable.imagine_coffee,
            category = "Coffee Shops"
        ),
        Recommendation(
            name = "Interzone",
            address = "1563 NW Monroe Ave, Corvallis, OR 97330",
            description = "Bohemian vibe, great espresso, and a cozy atmosphere for studying or hanging out. Just what we were hoping to find! An independent coffee shop with great coffee, good fresh muffins and bagels. Colourful with art pieces for decor, this coffee shop had a barista who worked with speed and efficiency, calling out the orders as he filled them.",
            imageResource = R.drawable.interzone,
            category = "Coffee Shops"
        ),
        Recommendation(
            name = "Coffee Culture Kings",
            address = "1195 NW Kings Blvd, Corvallis, OR 97330",
            description = "Known for friendly staff, delicious lattes, and comfy seating areas. The coffee here is smooth without any bitterness, sign of good quality beans roasted correctly. I had my standard 2 shot cappuccino. Service was pleasant. Since it was late, 2 pm, there wasn't much left in baked Goods so I had to settle for a toasted bagel with lox spread. It was good but I regret that I could not try any of their in house baked goods.",
            imageResource = R.drawable.coffee_culture,
            category = "Coffee Shops"
        ),
        Recommendation(
            name = "Dutch Bros Coffee",
            address = "922 NW Circle Blvd, Corvallis, OR 97330",
            description = "Drive-thru coffee with a cult following. Try their signature Rebel energy drinks! We don't have to go into specifics but Dutch Bros is legendary. if you have never tried ti then you are definitely missing out ",
            imageResource = R.drawable.dutch_bros,
            category = "Coffee Shops"
        ),
        Recommendation(
            name = "Allann Bros Coffee",
            address = "2541 NW Monroe Ave, Corvallis, OR 97330",
            description = "Classic Oregon coffee roaster with smooth blends and a laid-back vibe. Absolutely obsessed with the chai tea and will never order anything else. Try and grab a window seat to watch the bustle of Oregon State's campus",
            imageResource = R.drawable.allann_bros,
            category = "Coffee Shops"
        ),

        // Restaurants
        Recommendation(
            name = "Block 15 Brewing",
            address = "300 SW Jefferson Ave, Corvallis, OR 97333",
            description = "Block 15 brewing was established in 2008 and includes a Corvallis Downtown Brewpub, south corvallis Production Brewery, Winery, and Tap Room. it was created to offer Corvallis a unique, from-the-source artisan beer alongside handmade pub food produced from local ingredients. A popular brewery known for its craft beers and casual pub fare.",
            imageResource = R.drawable.block15_brewing,
            category = "Restaurants"
        ),
        Recommendation(
            name = "Delicias Valley Cafe",
            address = "933 NW Circle Blvd, Corvallis, OR 97330",
            description = "A favorite Mexican restaurant in Corvallis with delicious dishes and a friendly owner. Great place for breakfast offer both Mexican favorites and all American breakfasts. Fresh coffee even brewed the decaf fresh. Highlight was the service hard working appreciated the business and friendly.",
            imageResource = R.drawable.delicias_valley,
            category = "Restaurants"
        ),
        Recommendation(
            name = "Bo & Vine Burger Bar",
            address = "144 SW Madison Ave, Corvallis, OR 97333",
            description = "Offers gourmet burgers with creative toppings and house-made sauces. Discover an award-winning menu at Bo & Vine, the local Oregon hotspot that has been a family-friendly favorite since 2017. Indulge in mouthwatering smash burgers, juicy chicken sandwiches, and crispy fries made daily from fresh Russet potatoes. With over 20 dipping sauces to choose from, you can customize your order to perfection. The shakes made with creamy Tillamook ice cream are the perfect way to round out your meal. Bo & Vine is proud to offer a wide selection of Oregon craft beers, local wines, and Jones Sodas on tap.",
            imageResource = R.drawable.bo_vine,
            category = "Restaurants"
        ),
        Recommendation(
            name = "Tary's Thai",
            address = "1562 NW Monroe Ave, Corvallis, OR 97330",
            description = "Authentic Thai flavors, large portions, and a warm, inviting environment. The food is absolutely delicious.. The service is good and the prices are reasonable. They offer a wide variety thai and chinese dishes with spice options from tame to eye watering hot. I highly recommend this restaurant of you are wanted something different from the regular local fare... Try the green curry with chicken three star hot.",
            imageResource = R.drawable.tarys_thai,
            category = "Restaurants"
        ),
        Recommendation(
            name = "Sky High Brewing",
            address = "160 NW Jackson Ave, Corvallis, OR 97330",
            description = "Rooftop seating with great views and a wide selection of craft beers. Since the restaurant is upstairs, looking for the building is a bit tricky. It is just a door, there are A frame signs in the street that tell you where you need to open the door. We went to the third floor. The view is beautiful and the place was quiet because there was a football game going on. The door took a while. Specially considering there were only three tables and two had already received their food. But the burger was juicy and so good. We also had the sweet potato fries, that was very good, specially with the chipotle mayo.",
            imageResource = R.drawable.sky_high_brewing,
            category = "Restaurants"
        ),

        // Parks
        Recommendation(
            name = "Avery Park and Natural Area",
            address = "1210 SW Avery Park Dr, Corvallis, OR 97333",
            description = "A spacious park featuring playgrounds, picnic areas, and natural spaces for families. The perfect spot for sunbathing during summer. There is a swing, a climbing wall and a small playzone for kids. A few sheds for hosting small gathering with grills and sinks! Plenty of space to play with pets. A couple of outdoor benches if you are feeling fancy and wanna enjoy the sunlight! The greenery is really enjoyable. A lot of parking spots",
            imageResource = R.drawable.avery_park,
            category = "Parks"
        ),
        Recommendation(
            name = "Willamette Park",
            address = "1350 SE Goodnight Ave, Corvallis, OR 97333",
            description = "Riverside park with trails, sports fields, and picnic areas. Beautiful multi use park along the Willamette river with several entrances that are wheelchair and dog friendly. The northern end has a multiplex baseball park and a boatramp. The southern end has a disc golf course, soccer fields, a playground and picnic shelter. There are paved bike paths and hiking trails that extend along the entire route and also go further south into an adjoining neighborhood and makes for a beautiful tranquil ride or hike.",
            imageResource = R.drawable.willamette_park,
            category = "Parks"
        ),
        Recommendation(
            name = "Bruce Starker Arts Park",
            address = "4485 SW Country Club Dr, Corvallis, OR 97333",
            description = "Combines natural beauty with artistic installations and open green spaces. Truly, a must see as far as parks go , kind of a hidden gem in the neighborhood it's situated in . Does group events and has a covered area, pond full of unique features plants , trails connect it to the rest of the area, as well as the fountain makes it a great place to picnic, walk dogs or enjoy a be ch time out by yourself to meditate ",
            imageResource = R.drawable.bruce_starker,
            category = "Parks"
        ),
        Recommendation(
            name = "Martin Luther King Jr. Park",
            address = "4905 NW Walnut Blvd, Corvallis, OR 97330",
            description = "A peaceful park with sports facilities, picnic areas, and walking trails. Good environment and not too much crowdy. An amazing place for a family afternoon picnic.",
            imageResource = R.drawable.ml_king_park,
            category = "Parks"
        ),
        Recommendation(
            name = "Chintimini Park",
            address = "2601 NW Tyler Ave, Corvallis, OR 97330",
            description = "Home to the Corvallis Community Center and a great spot for birdwatching. I loved everything about this park, except the No Dogs policy, but I can understand that. The grass is really nice, I can see why they would want to protect it. The Rec Center is great: nice, clean, modern, has all the amenities you could want.",
            imageResource = R.drawable.chintimini_park,
            category = "Parks"
        )
    )

    // Function to filter recommendations by category
    fun getRecommendationsByCategory(categoryName: String): List<Recommendation> {
        return recommendations.filter { it.category == categoryName }
    }
}