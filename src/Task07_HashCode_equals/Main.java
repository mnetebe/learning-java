package Task07_HashCode_equals;

public class Main {
    public static void main(String[] args){
        User user1 = new User("Павел", 20);
        User user2 = new User("Павел", 21);
        User user3 = new User("Александр", 21);
        User user4 = new User("Олег", 22);

        boolean equality =  user1.equals(user2);
       // System.out.println(equality);
        System.out.println(user1.hashCode());
        System.out.println(user2.hashCode());


    }
}
