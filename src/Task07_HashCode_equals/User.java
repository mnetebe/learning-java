package Task07_HashCode_equals;

import java.util.Objects;

public class User {
    public User(String name, int age){
        this.name = name;
        this.age = age;
    }
    public void info(){
        System.out.println("info");
    }
    String name;
    int age;

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || this.getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return age == user.age && Objects.equals(name, user.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(name, age);
    }
}
