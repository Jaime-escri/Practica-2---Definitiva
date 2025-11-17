package tp1.logic.gameobjects;

import java.util.Arrays;
import java.util.List;

import tp1.control.Command;
import tp1.logic.GameObject;
import tp1.logic.GameWorld;

public class GameObjectFactory  {
    private static final List<GameObject> availableObjects = Arrays.asList(
        new Mario(),
        new Goomba(),
        new Land(),
        new ExitDoor(),
        new Mushroom(),
        new Box()
    );

    public static GameObject parse(String[] objWords, GameWorld world){
        for(GameObject a : availableObjects){
            GameObject parsed = a.parse(objWords, world);
            if(parsed != null){
                return parsed;
            }
        }
        return null;
    }
}
