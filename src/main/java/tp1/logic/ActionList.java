package tp1.logic;


import java.util.ArrayList;
import java.util.List;

public class ActionList {
    private List<Action> actions = new ArrayList<>();

    public  void addStringAction(String[] command){
        int num = command.length;
        if(num > 5){
            num = 5;
        }

        for(int i = 1; i < num; i++){
            Action act = Action.stringToAction(command[i]);
            actions.add(act);
        }
    }

    public void add(Action act){
        if(act != null){
            actions.add(act);
        }
        
    }

    public void ignoreInstructions(List<Action> actionList){ //Eliminamos las acciones que se "contradicen"
        
        for(int i = 0; i < actionList.size() - 1; i++){

            String current = Action.actionToString(actionList.get(i));
            if(current == "LEFT"){
                for(int j = i + 1; j < actionList.size(); j++){

                    String next = Action.actionToString(actionList.get(j));
                    if(next == "RIGHT"){
                        actionList.remove(j);
                    }
                }

            }
           if(current == "RIGHT"){
            for(int j = i + 1; j < actionList.size(); j++){

                    String next = Action.actionToString(actionList.get(j));
                    if(next == "LEFT"){
                        actionList.remove(j);
                    }
                }
           }
            
            if(current == "DOWN"){
            for(int j = i + 1; j < actionList.size(); j++){

                    String next = Action.actionToString(actionList.get(j));
                    if(next == "UP"){
                        actionList.remove(j);
                    }
                }
           }

            if(current == "UP"){
            for(int j = i + 1; j < actionList.size(); j++){

                    String next = Action.actionToString(actionList.get(j));
                    if(next == "DOWN"){
                        actionList.remove(j);
                    }
                }
           }
           
        }
    }

    public List<Action> getActions(){
        return actions;
    }

    public void clear(){
        actions.clear();
    }
}
