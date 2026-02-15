public record Monument(String name, String description) implements EnvironmentElement {
    @Override
    public String describe() {
        return "Грандиозный " + name + " в виде " + description;
    }
    
    @Override
    public void interact(Character character) {
        System.out.println("🪦 " + describe());
        character.setState(new HappyState());
    }
    
    // Базовые методы для соответствия требованиям
    @Override
    public String toString() {
        return describe();
    }
}