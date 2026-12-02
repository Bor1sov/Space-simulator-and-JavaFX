package modules.model;

public interface Damageable {
    void takeDamage(int damageValue);
    boolean isDestroyed();
}
