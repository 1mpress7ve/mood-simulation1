public class HappyState extends CharacterState {
    @Override
    public void handleGoodEvent(Character character) {
        System.out.println("😄 [Счастлив] Ура! Нашли клад! +20 к весу, +100 к высоте");
        character.changeWeight(20);
        character.changeAltitude(100);
    }

    @Override
    public void handleBadEvent(Character character) {
        System.out.println("😟 [Счастлив] О нет, шторм! Но я оптимист — снижаемся плавно");
        character.changeAltitude(-50);
    }

    @Override
    public Mood getMood() {
        return Mood.HAPPY;
    }
}