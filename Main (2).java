public class Main {
public static void method(List<Order> orders, int UserId) {
Map<Integer, List<Order>> orderUsers = new HashMap<>();
for (Order o : orders) {
    int key = o.getUserId();
    orderUsers.putIfAbsent(key, new ArrayList<>());
    orderUsers.get(key).add(o);
}
System.out.print(orderUsers.get(UserId));
}
public static void main(String[] args) {    
List<Order> orders = List.of(
    new Order(12, 1234),
    new Order(21, 4756),
    new Order(13, 4756),
    new Order(14, 1245),
    new Order(16, 1245),
    new Order(11, 4756),
    new Order(19, 1235),
    new Order(22, 1231)
    );
    nethod(orders, 4756);
}
}
