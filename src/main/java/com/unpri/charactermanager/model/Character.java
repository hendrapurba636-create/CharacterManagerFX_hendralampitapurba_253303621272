
package com.unpri.charactermanager.model;

public class Character {

    private int id;
    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;
    private int mana;

    private static int totalCharacterCreated = 0;

    public Character(String name, CharacterType type) {
        this(name, type, 1, 100, 10);
    }

    public Character(String name, CharacterType type,
                     int level, int hitPoints, int attackPower) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }

        if (!name.equals(name.trim())) {
            throw new IllegalArgumentException(
                "Nama tidak boleh diawali atau diakhiri spasi"
            );
        }

        if (type == null) {
            throw new IllegalArgumentException("Role wajib dipilih");
        }

        if (level < 1 || level > 99) {
            throw new IllegalArgumentException("Level harus 1-99");
        }

        if (hitPoints < 1 || attackPower < 0) {
            throw new IllegalArgumentException("Nilai karakter tidak valid");
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException("MAGE maksimal level 60");
        }

        this.id = ++totalCharacterCreated;
        this.name = name;
        this.type = type;
        this.level = level;
        this.hitPoints = hitPoints;
        this.attackPower = attackPower;
        this.mana = 0;
    }

    public Character(String name, CharacterType type, int level) {
        this(name, type, level, 100, 10);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
        this.type = type;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public int getAttack() {
        return attackPower;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setAttack(int attackPower) {
        this.attackPower = attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public boolean isAlive() {
        return hitPoints > 0;
    }

    public void levelUp() {
        level++;
    }

    public static int getTotalCharacterCreated() {
        return totalCharacterCreated;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Character)) return false;

        Character other = (Character) obj;
        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return "Character{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type=" + type +
                ", level=" + level +
                ", hitPoints=" + hitPoints +
                ", attackPower=" + attackPower +
                ", mana=" + mana +
                '}';
    }
}