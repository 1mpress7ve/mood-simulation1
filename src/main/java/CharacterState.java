public abstract class CharacterState {
    public abstract void handleGoodEvent(Character character);
    public abstract void handleBadEvent(Character character);
    public abstract Mood getMood();
}