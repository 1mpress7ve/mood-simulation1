public class MoodSimulation {
    public static void main(String[] args) {
        Character hero = new Character();
        
        // Объекты из исходного текста
        System.out.println("📚 ОБЪЕКТЫ ИЗ ТЕКСТА:");
        River strangeRiver = new River("Река Странная");
        Monument monument = new Monument("цилиндрической формы памятник", "Змеиного надгробия");
        
        System.out.println(strangeRiver.describe());
        System.out.println(monument.describe());
        
        hero.interactWith(strangeRiver);
        hero.interactWith(monument);
        
        // Сценарии поведения
        System.out.println("\n🎭 СЦЕНАРИИ ПОВЕДЕНИЯ:");
        hero.reactToEvent(EventType.GOOD);  // Нейтральное состояние
        hero.reactToEvent(EventType.BAD);
        
        hero.setState(new HappyState());
        hero.reactToEvent(EventType.GOOD);  // Счастливое состояние
        
        hero.setState(new AnxiousState());
        try {
            hero.changeWeight(-80);  // Искусственное критическое состояние
            hero.checkWeight();
        } catch (WeightCheckException e) {
            System.out.println("❗ Поймано проверяемое исключение: " + e.getMessage());
        }
        
        // Аварийный режим — анонимный класс с полной реализацией
        System.out.println("\n🚨 АВАРИЙНЫЙ РЕЖИМ:");
        CharacterState emergencyState = new CharacterState() {
            @Override
            public void handleGoodEvent(Character c) {
                System.out.println("🛑 [АВАРИЯ] Игнорируем хорошие события — только выживание!");
            }

            @Override
            public void handleBadEvent(Character c) {
                System.out.println("💥 [АВАРИЯ] КРИТИЧЕСКАЯ СИТУАЦИЯ! Сбрасываем ВЕСЬ груз");
                c.changeWeight(-c.getWeight() + 5);
            }

            @Override
            public Mood getMood() {
                return Mood.ANXIOUS;
            }
        };
        
        hero.setState(emergencyState);
        hero.reactToEvent(EventType.BAD);
        
        // Проверка equals() и hashCode()
        System.out.println("\n✅ ПРОВЕРКА СРАВНЕНИЯ:");
        Character heroCopy = new Character();
        heroCopy.setState(new NeutralState());
        
        System.out.println("Исходный персонаж: " + hero);
        System.out.println("Копия персонажа: " + heroCopy);
        System.out.println("Равны? " + hero.equals(heroCopy));
        System.out.println("Hashcode исходного: " + hero.hashCode());
        System.out.println("Hashcode копии: " + heroCopy.hashCode());
    }
}