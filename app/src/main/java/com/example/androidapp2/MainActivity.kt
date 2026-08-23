package com.example.androidapp2

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID


/*
 * Represents one coffee order.
 *
 * Each order contains:
 * - A unique ID
 * - Customer name
 * - Drink name
 * - Selected drink size
 */
data class CoffeeOrder(
    val id: String = UUID.randomUUID().toString(),
    val customerName: String,
    val drinkName: String,
    val size: String
)


/*
 * Main Activity for the Tim Hortons Android application.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Displays the main application interface.
        setContent {
            MaterialTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    TimHortonsApp()
                }
            }
        }
    }
}


/*
 * Main screen for the Tim Hortons ordering application.
 *
 * The screen allows the user to:
 * - Enter a customer name
 * - Enter a drink name
 * - Select a drink size
 * - Add an order
 * - View all orders
 * - Delete orders
 * - See the total number of orders
 */
@Composable
fun TimHortonsApp() {

    // Gets the current Android application context.
    val context = androidx.compose.ui.platform.LocalContext.current


    /*
     * Loads previously saved orders from SharedPreferences.
     *
     * mutableStateListOf allows the interface to update
     * automatically when orders are added or deleted.
     */
    val orders = remember {
        mutableStateListOf<CoffeeOrder>().apply {
            addAll(loadOrders(context))
        }
    }


    // Stores the customer name entered by the user.
    var customerName by remember {
        mutableStateOf("")
    }


    // Stores the drink name entered by the user.
    var drinkName by remember {
        mutableStateOf("")
    }


    // Stores the currently selected drink size.
    var selectedSize by remember {
        mutableStateOf("Medium")
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        // Application title.
        Text(
            text = "☕ Tim Hortons Orders",
            fontSize = 30.sp,
            color = MaterialTheme.colorScheme.primary
        )


        Spacer(
            modifier = Modifier.height(10.dp)
        )


        // Displays the total number of orders.
        Text(
            text = "Total Orders: ${orders.size}",
            style = MaterialTheme.typography.titleMedium
        )


        Spacer(
            modifier = Modifier.height(20.dp)
        )


        /*
         * Customer name input field.
         */
        OutlinedTextField(
            value = customerName,

            onValueChange = {
                customerName = it
            },

            label = {
                Text("Customer Name")
            },

            modifier = Modifier.fillMaxWidth(),

            singleLine = true
        )


        Spacer(
            modifier = Modifier.height(12.dp)
        )


        /*
         * Drink name input field.
         */
        OutlinedTextField(
            value = drinkName,

            onValueChange = {
                drinkName = it
            },

            label = {
                Text("Drink Name")
            },

            modifier = Modifier.fillMaxWidth(),

            singleLine = true
        )


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        /*
         * Displays the coffee size options.
         *
         * The user can select:
         * Small
         * Medium
         * Large
         */
        Text(
            text = "Select Size",
            style = MaterialTheme.typography.titleMedium
        )


        Spacer(
            modifier = Modifier.height(8.dp)
        )


        Row(
            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            /*
             * Small size button.
             */
            if (selectedSize == "Small") {

                Button(
                    onClick = {
                        selectedSize = "Small"
                    }
                ) {
                    Text("Small")
                }

            } else {

                OutlinedButton(
                    onClick = {
                        selectedSize = "Small"
                    }
                ) {
                    Text("Small")
                }
            }


            /*
             * Medium size button.
             */
            if (selectedSize == "Medium") {

                Button(
                    onClick = {
                        selectedSize = "Medium"
                    }
                ) {
                    Text("Medium")
                }

            } else {

                OutlinedButton(
                    onClick = {
                        selectedSize = "Medium"
                    }
                ) {
                    Text("Medium")
                }
            }


            /*
             * Large size button.
             */
            if (selectedSize == "Large") {

                Button(
                    onClick = {
                        selectedSize = "Large"
                    }
                ) {
                    Text("Large")
                }

            } else {

                OutlinedButton(
                    onClick = {
                        selectedSize = "Large"
                    }
                ) {
                    Text("Large")
                }
            }
        }


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        /*
         * Adds a new coffee order.
         *
         * Empty customer names and drink names
         * are not allowed.
         */
        Button(
            onClick = {

                // Checks that both required fields contain information.
                if (
                    customerName.isNotBlank() &&
                    drinkName.isNotBlank()
                ) {

                    // Creates a new coffee order.
                    val newOrder = CoffeeOrder(
                        customerName = customerName.trim(),
                        drinkName = drinkName.trim(),
                        size = selectedSize
                    )


                    // Adds the new order to the list.
                    orders.add(newOrder)


                    // Saves the updated order list.
                    saveOrders(
                        context,
                        orders
                    )


                    // Clears the input fields after adding the order.
                    customerName = ""
                    drinkName = ""

                    // Resets the size to Medium.
                    selectedSize = "Medium"
                }
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Add Order")
        }


        Spacer(
            modifier = Modifier.height(16.dp)
        )


        /*
         * Displays a message when there are no orders.
         */
        if (orders.isEmpty()) {

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            Text(
                text = "No coffee orders yet ☕",
                style = MaterialTheme.typography.titleMedium
            )

        } else {


            /*
             * Displays all saved coffee orders.
             */
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),

                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(
                    items = orders,
                    key = {
                        it.id
                    }
                ) { order ->


                    /*
                     * Displays one individual order.
                     */
                    OrderCard(

                        order = order,

                        onDelete = {

                            // Removes the selected order.
                            orders.remove(order)

                            // Saves the updated list.
                            saveOrders(
                                context,
                                orders
                            )
                        }
                    )
                }
            }
        }
    }
}


/*
 * Displays one coffee order inside a card.
 *
 * Each card contains:
 * - Customer name
 * - Drink name
 * - Drink size
 * - Delete button
 */
@Composable
fun OrderCard(
    order: CoffeeOrder,
    onDelete: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {


            /*
             * Displays the order information.
             */
            Column(
                modifier = Modifier.weight(1f)
            ) {

                // Displays the customer's name.
                Text(
                    text = order.customerName,
                    style = MaterialTheme.typography.titleMedium
                )


                // Displays the selected drink.
                Text(
                    text = order.drinkName,
                    style = MaterialTheme.typography.bodyLarge
                )


                // Displays the selected size.
                Text(
                    text = "Size: ${order.size}",

                    style = MaterialTheme.typography.bodySmall,

                    color = MaterialTheme.colorScheme.primary
                )
            }


            /*
  * Deletes this order.
  *
  * A regular Button is used instead of
  * Material Icons to avoid requiring
  * an additional icon dependency.
  */
            OutlinedButton(
                onClick = onDelete
            ) {
                Text("Delete")
            }
        }
    }
}


/*
 * Saves all coffee orders to SharedPreferences.
 *
 * JSON is used to convert the list of orders
 * into a format that can be stored locally.
 */
fun saveOrders(
    context: android.content.Context,
    orders: List<CoffeeOrder>
) {

    try {

        // Creates a JSON array for all orders.
        val jsonArray = JSONArray()


        // Converts every order into a JSON object.
        for (order in orders) {

            val jsonObject = JSONObject()

            jsonObject.put(
                "id",
                order.id
            )

            jsonObject.put(
                "customerName",
                order.customerName
            )

            jsonObject.put(
                "drinkName",
                order.drinkName
            )

            jsonObject.put(
                "size",
                order.size
            )


            // Adds the order to the JSON array.
            jsonArray.put(jsonObject)
        }


        /*
         * Opens the application's local preferences.
         */
        val preferences = context.getSharedPreferences(
            "TimHortonsPreferences",
            Context.MODE_PRIVATE
        )


        /*
         * Saves the JSON array as a String.
         */
        preferences.edit()
            .putString(
                "SavedOrders",
                jsonArray.toString()
            )
            .apply()

    } catch (exception: Exception) {

        // Prevents the application from crashing
        // if saving the data fails.
    }
}


/*
 * Loads previously saved coffee orders.
 *
 * If no orders have been saved yet,
 * an empty list is returned.
 */
fun loadOrders(
    context: android.content.Context
): List<CoffeeOrder> {

    val orders = mutableListOf<CoffeeOrder>()


    try {

        /*
         * Opens the application's local preferences.
         */
        val preferences = context.getSharedPreferences(
            "TimHortonsPreferences",
            Context.MODE_PRIVATE
        )


        /*
         * Gets the saved JSON string.
         */
        val savedOrders = preferences.getString(
            "SavedOrders",
            null
        )


        // Returns an empty list if there is no saved data.
        if (savedOrders.isNullOrEmpty()) {
            return orders
        }


        /*
         * Converts the saved String back into
         * a JSON array.
         */
        val jsonArray = JSONArray(savedOrders)


        /*
         * Reads every saved order.
         */
        for (index in 0 until jsonArray.length()) {

            val jsonObject = jsonArray.getJSONObject(index)


            val order = CoffeeOrder(

                id = jsonObject.getString("id"),

                customerName = jsonObject.getString(
                    "customerName"
                ),

                drinkName = jsonObject.getString(
                    "drinkName"
                ),

                size = jsonObject.getString(
                    "size"
                )
            )


            // Adds the order to the list.
            orders.add(order)
        }

    } catch (exception: Exception) {

        /*
         * If saved data cannot be read,
         * return the orders already loaded.
         */
    }


    return orders
}