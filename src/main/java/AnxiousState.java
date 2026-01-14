public class AnxiousState extends CharacterState {
    @Override
    public void handleGoodEvent(Character character) {
        System.out.println("😅 [Тревога] Клад? Наверное, ловушка... +5 к весу");
        character.changeWeight(5);
    }

    @Override
    public void handleBadEvent(Character character) {
        System.out.println("😱 [Тревога] ШТОРМ! ПАНИКА! Резко снижаемся и сбрасываем груз");
        character.changeAltitude(-200);
        character.changeWeight(-30);
        if (character.getWeight() < 50) {
            throw new WeightException("Слишком мало веса! Критическая ситуация.");
        }
    }

    @Override
    public Mood getMood() {
        return Mood.ANXIOUS;
    }
}