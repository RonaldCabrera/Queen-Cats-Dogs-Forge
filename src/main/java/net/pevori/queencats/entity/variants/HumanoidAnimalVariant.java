package net.pevori.queencats.entity.variants;

public interface HumanoidAnimalVariant {
    int id = 0;

    default int getId() {
        return this.id;
    }

    static HumanoidAnimalVariant byId(int id) {
        return null;
    }
}