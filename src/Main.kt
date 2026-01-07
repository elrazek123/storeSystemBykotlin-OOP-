// Interfaces
interface Purchasable {
    fun buyProduct(product: Product)
}

interface Manageable {
    fun addProduct(product: Product)
    fun removeProduct(productId: Int)
}

interface Deliverable {
    fun deliverOrder(orderId: Int)
}

// Product Class
data class Product(val name: String, val price: Double, val id: Int)

// Abstract User Class
abstract class User(protected val name: String, protected val id: Int) {
    abstract fun introduceYourself()
}

// Customer Class
class Customer(name: String, id: Int) : User(name, id), Purchasable {
    private val purchaseList = mutableListOf<Product>()

    override fun buyProduct(product: Product) {
        purchaseList.add(product)
    }

    override fun introduceYourself() {
        println("I'm a Customer: $name, ID: $id")
        println("Borrowed Products:")
        if (purchaseList.isEmpty()) {
            println("  None")
        } else {
            purchaseList.forEach { println("  ${it.name} (ID: ${it.id}, Price: ${it.price})") }
        }
    }
}

// Admin Class
class Admin(name: String, id: Int) : User(name, id), Manageable {
    private val managedProducts = mutableListOf<Product>()

    override fun addProduct(product: Product) {
        managedProducts.add(product)
    }

    override fun removeProduct(productId: Int) {
        val removed = managedProducts.removeIf { it.id == productId }
        if (!removed) println("No product found with ID $productId")
    }

    override fun introduceYourself() {
        println("I'm an Admin: $name, ID: $id")
        println("Managed Products Count: ${managedProducts.size}")
    }
}

// Delivery Class
class Delivery(name: String, id: Int) : User(name, id), Deliverable {
    private val deliveredOrders = mutableListOf<Int>()

    override fun deliverOrder(orderId: Int) {
        if (!deliveredOrders.contains(orderId)) {
            deliveredOrders.add(orderId)
        } else {
            println("Order $orderId has already been delivered.")
        }
    }

    override fun introduceYourself() {
        println("I'm a Delivery Person: $name, ID: $id")
        println("Delivered Orders Count: ${deliveredOrders.size}")
    }
}

// Main Function
fun main() {
    val users: List<User> = listOf(
        Admin("Ahmed", 12),
        Customer("Mona", 34),
        Delivery("Mohamed", 45)
    )

    val product1 = Product("Samsung S23 Ultra", 234.0, 1)
    val product2 = Product("iPhone 16", 234.0, 2)
    val product3 = Product("SDfdsf", 23424.0, 4)

    users.forEach {
        user ->
        when (user) {
            is Admin -> {
                user.addProduct(product1)
                user.addProduct(product2)
                user.removeProduct(2)
            }
            is Customer -> {
                user.buyProduct(product3)
            }
            is Delivery -> {
                user.deliverOrder(2)
                user.deliverOrder(2)
            }
        }
        user.introduceYourself()
        println("-----")
    }
}
