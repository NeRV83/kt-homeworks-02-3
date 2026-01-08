fun main() {
    val amount = 15_000_00 // в копейках
    val isRegularCustomer = true
    val discount = (if (amount >= 10_001_00) amount * 0.05 else if (amount >= 1_001_00) 100 else 0).toInt()
    val regularCustomerDiscount = (if (isRegularCustomer) (amount - discount) * 0.01 else 0).toInt()
    println("Стоимость покупки составит ${(amount - discount - regularCustomerDiscount) / 100} рублей")
}