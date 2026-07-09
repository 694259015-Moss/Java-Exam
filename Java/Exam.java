void main() {
    IO.print("Enter price of one dress: ");
    double pd = Double.parseDouble(IO.readln());

    IO.print("Enter number of dress to buy: ");
    double nd = Double.parseDouble(IO.readln());

    IO.print("Enter discount rate: ");
    double dr = Double.parseDouble(IO.readln());

    IO.println("------------------------------------");

    double cost = pd * nd;
    IO.println("Total cost: " + cost + " bath");

    double discount = cost * (dr / 100.00);
    IO.println("DiscountAmount " + String.format("%.2f", discount) + " bath");

    double net = cost - discount;
    IO.println("Net Pay: " + net + " bath");
}