import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Character {
    private int weight = 100;
    private int altitude = 500;
    private CharacterState state = new NeutralState();
    private final List<String> encounteredElements = new ArrayList<>();

    public void setState(CharacterState state) {
        this.state = state;
        System.out.println("🔄 Настроение изменено: " + state.getMood());
    }

    public void reactToEvent(EventType eventType) {
        System.out.println("\n⚡ Событие: " + (eventType == EventType.GOOD ? "ХОРОШЕЕ" : "ПЛОХОЕ"));
        try {
            if (eventType == EventType.GOOD) {
                state.handleGoodEvent(this);
            } else {
                state.handleBadEvent(this);
            }
            checkWeight();
        } catch (WeightException e) {
            System.out.println("❌ Непроверяемое исключение: " + e.getMessage());
            setState(new AnxiousState());
        } catch (WeightCheckException e) {
            System.out.println("⚠️ Проверяемое исключение: " + e.getMessage());
            setState(new AnxiousState());
        }
        System.out.println("📊 Текущее состояние: " + this);
    }

    public void changeWeight(int delta) {
        weight += delta;
        if (weight <= 0) {
            throw new WeightException("Вес не может быть отрицательным!");
        }
    }

    public void changeAltitude(int delta) {
        altitude += delta;
    }

    public void checkWeight() throws WeightCheckException {
        if (weight < 30) {
            throw new WeightCheckException("Критически низкий вес! Требуется корректировка.");
        }
    }

    public void interactWith(River river) {
        System.out.println("\n🔍 Взаимодействие с рекой:");
        river.interact(this);
        encounteredElements.add(river.getName());
        System.out.println("🗺️ Всего объектов в истории: " + encounteredElements.size());
    }

    public void interactWith(Monument monument) {
        System.out.println("\n🔍 Взаимодействие с памятником:");
        monument.interact(this);
        encounteredElements.add(monument.getName());
        System.out.println("🗺️ Всего объектов в истории: " + encounteredElements.size());
    }

    public int getWeight() {
        return weight;
    }

    public int getAltitude() {
        return altitude;
    }

    public Mood getMood() {
        return state.getMood();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Character character = (Character) o;
        return weight == character.weight &&
               altitude == character.altitude &&
               Objects.equals(state.getMood(), character.state.getMood());
    }

    @Override
    public int hashCode() {
        return Objects.hash(weight, altitude, state.getMood());
    }

    @Override
    public String toString() {
        return "вес=" + weight + ", высота=" + altitude + ", настроение=" + getMood();
    }

    static class River {
        private final String name;
        
        public River(String name) {
            this.name = name;
        }
        
        public String getName() {
            return name;
        }
        
        public String describe() {
            return "Широкая река " + name + ", когда-то прокладывавшая себе дорогу через предгорья";
        }
        
        public void interact(Character character) {
            System.out.println("🌊 " + describe());
            character.changeAltitude(-20);
        }
    }
    
    static class Monument {
        private final String name;
        private final String description;
        
        public Monument(String name, String description) {
            this.name = name;
            this.description = description;
        }
        
        public String getName() {
            return name;
        }
        
        public String describe() {
            return "Грандиозный " + name + " в виде " + description;
        }
        
        public void interact(Character character) {
            System.out.println("🪦 " + describe());
            character.setState(new HappyState());
        }
    }
}