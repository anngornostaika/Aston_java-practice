import java.util.Objects;

public class CollidingKey {
    private final String name;
    private final int fixedHash;

    public CollidingKey(String name, int fixedHash) {
        this.name = name;
        this.fixedHash = fixedHash;
    }

    @Override
    public int hashCode() {
        return fixedHash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CollidingKey)) return false;
        CollidingKey that = (CollidingKey) obj;
        return fixedHash == that.fixedHash && Objects.equals(name, that.name);
    }

    @Override
    public String toString() {
        return name + "(hash=" + fixedHash + ")";
    }
}
