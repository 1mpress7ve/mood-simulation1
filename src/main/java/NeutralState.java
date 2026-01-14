public class NeutralState extends CharacterState {
    @Override
    public void handleGoodEvent(Character character) {
        System.out.println("🙂 [Нейтралитет] Нашли клад. +10 к весу");
        character.changeWeight(10);
    }

    @Override
    public void handleBadEvent(Character character) {
        System.out.println("😐 [Нейтралитет] Шторм. Снижаемся на 100 метров");
        character.changeAltitude(-100);
    }

    @Override
    public Mood getMood() {
        return Mood.NEUTRAL;
    }
}