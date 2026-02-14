public class Order
{
int id;
int UserId;
public Order (int id, int UserId) {
    this.id = id;
    this.UserId = UserId;
}
public int getUserId() {
    return UserId;
}
public String toString() {
    return "Order " + id;
}
}