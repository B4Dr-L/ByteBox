package com.example.bytebox.data

import com.example.bytebox.R
import com.example.bytebox.data.model.Product

/*class ProductDataSource {
    private val products = listOf(
        Product(
            id = 1,
            name = "Arduino Uno R4 WiFi",
            price = 499.99,
            category = "Microcontrollers",
            imageRes = R.drawable.arduino,
            shortdesc = "Beginner-friendly microcontroller with Wi-Fi",
            inStock = true,
            description = "The Arduino Uno R4 WiFi upgrades the classic board with a 32-bit RA4M1 processor and an ESP32-S3 module for built-in Wi-Fi and Bluetooth connectivity. It also features an onboard 12x8 LED matrix for quick prototyping without external hardware."
        ),
        Product(
            id = 2,
            name = "Raspberry Pi 5 (8GB)",
            price = 649.99,
            category = "Microcontrollers",
            imageRes = R.drawable.raspberry_pi,
            shortdesc = "A powerful single board computer",
            inStock = false,
            // Variable Null:
            description = null
        ),
        Product(
            id = 3,
            name = "DHT22 Sensor",
            price = 69.99,
            category = "Sensors",
            imageRes = R.drawable.dht22,
            shortdesc = "Temperature & Humidity Sensor",
            inStock = true,
            description = "A calibrated digital signal output sensor for measuring temperature and humidity. It reads -40 to 80°C with 0.5°C accuracy and 0-100% humidity, making it ideal for environmental weather stations."
        ),
        Product(
            id = 4,
            name = "HC-SR04 Ultrasonic",
            price = 24.99,
            category = "Sensors",
            imageRes = R.drawable.hc_sr04,
            shortdesc = "Ultrasonic Distance Module",
            inStock = true,
            description = "A non-contact distance measurement module capable of sensing ranges from 2cm to 400cm. It offers high accuracy and stable readings, perfect for obstacle avoidance robots."
        ),
        Product(
            id = 5,
            name = "HC-SR501 PIR Sensor",
            price = 29.99,
            category = "Sensors",
            imageRes = R.drawable.pir_sensor,
            shortdesc = "Motion Detection Module",
            inStock = true,
            description = "A passive infrared sensor designed to detect motion based on the infrared heat emitted by moving bodies. It features adjustable sensitivity and time delay, widely used in security systems and automated lighting."
        )
    )
    fun loadProducts(): List<Product> {
        return products
    }

    fun loadProductById(productId: Int): Product? {
        return products.find { it.id == productId }
    }
}
*/