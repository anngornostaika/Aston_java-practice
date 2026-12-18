public class Main {
    public static void main(String[] args) {
        //Пример 1: обычные ключи с автоматическим hashCode()
        MyHashMap<String, Integer> map = new MyHashMap<>(4, 0.75);

        System.out.println("Обычные ключи: ");
        System.out.println("метод put(apple, 10) -> " + map.put("apple", 10));
        System.out.println("метод put(banana, 20) -> " + map.put("banana", 20));
        System.out.println("метод put(cherry, 30) -> " + map.put("cherry", 30));
        System.out.println("метод get(banana) -> " + map.get("banana"));
        System.out.println("метод size -> " + map.size());

        System.out.println("put(apple, 15) -> " + map.put("apple", 15));
        map.put("orange", 40);
        map.put("strawberry", 50);
        System.out.println("size после роста -> " + map.size());
        System.out.println("get(apple) -> " + map.get("apple"));
        System.out.println("get(strawberry) -> " + map.get("strawberry"));

        map.put(null, 999);
        System.out.println("get(null) -> " + map.get(null));
        System.out.println("remove(banana) -> " + map.remove("banana"));
        System.out.println("get(banana) после remove -> " + map.get("banana"));
        System.out.println("size в конце обычного теста -> " + map.size());

        //Пример 2: коллизии (разные ключи с одинаковым hashCode)
        MyHashMap<CollidingKey, String> collisionMap = new MyHashMap<>(2, 0.75);

        CollidingKey k1 = new CollidingKey("key1", 12345);
        CollidingKey k2 = new CollidingKey("key2", 12345);
        CollidingKey k1Copy = new CollidingKey("key1", 12345);

        System.out.println("Коллизии с одинаковым hashCode: ");
        System.out.println("put(k1) -> " + collisionMap.put(k1, "первое"));
        System.out.println("put(k2) -> " + collisionMap.put(k2, "второе"));
        System.out.println("size -> " + collisionMap.size());

        System.out.println("get(k1) -> " + collisionMap.get(k1));
        System.out.println("get(k2) -> " + collisionMap.get(k2));
        System.out.println("get(k1Copy) -> " + collisionMap.get(k1Copy));

        System.out.println("put(k1Copy) -> " + collisionMap.put(k1Copy, "обновлённое первое"));
        System.out.println("get(k1) -> " + collisionMap.get(k1));
        System.out.println("get(k2) -> " + collisionMap.get(k2));
        System.out.println("size -> " + collisionMap.size());

        System.out.println("remove(k1) -> " + collisionMap.remove(k1));
        System.out.println("get(k1) после remove -> " + collisionMap.get(k1));
        System.out.println("get(k2) после remove k1 -> " + collisionMap.get(k2));
        System.out.println("size -> " + collisionMap.size());

        System.out.println("Проверка некорректных параметров конструктора:");
        try {
            new  MyHashMap<>(0, 0.80);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано (initialCapacity = 0) -> " + e.getMessage());
        }

        try {
            new  MyHashMap<>(-0.80);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано (loadFactor = -0.80) -> " + e.getMessage());
        }
    }
}