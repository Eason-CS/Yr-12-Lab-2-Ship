public class Star {
    private String actorName;
    private String characterName;

    public Star(String actorName, String characterName){
        this.actorName = actorName;
        this.characterName = characterName;
    }

    public String getActorName(){
        return actorName;
    }

    public String getCharacterName(){
        return characterName;
    }

    public void setActorName(String actorName){
        this.actorName = actorName;
    }

    public void setCharacterName(String characterName){
        this.characterName = characterName;
    }

    public String toString(){
        return actorName + " is " + characterName;
    }

}
