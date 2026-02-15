public record River(String name) implements EnvironmentElement {
    @Override
    public String describe() {
        return "Широкая река " + name + ", когда-то прокладывавшая себе дорогу через предгорья";
    }
    
    @Override
    public void interact(Character character) {
        System.out.println("🌊 " + describe());
        character.changeAltitude(-20);
    }
    
    // Базовые методы для соответствия требованиям
    @Override
    public String toString() {
        return describe();
    }
}