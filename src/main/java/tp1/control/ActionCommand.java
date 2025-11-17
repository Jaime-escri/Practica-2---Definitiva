package tp1.control;
import java.util.ArrayList;
import java.util.List;

import tp1.logic.Action;
import tp1.logic.ActionList;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;


public class ActionCommand extends AbstractCommand{
    private static final String NAME = Messages.COMMAND_ACTION_NAME;
    private static final String SHORTCUT = Messages.COMMAND_ACTION_SHORTCUT;
    private static final String DETAILS = Messages.COMMAND_ACTION_DETAILS;
    private static final String HELP = Messages.COMMAND_ACTION_HELP;
    private ActionList listActions;

    public ActionCommand(){
        super(NAME,SHORTCUT,DETAILS,HELP);
    }

    private ActionCommand(ActionList list){
        super(NAME,SHORTCUT,DETAILS,HELP);
       this.listActions = list;
    }

    public Command parse(String[] words){
        if(matchCommand(words[0])){
            ActionList list = new ActionList();
            list.addStringAction(words);
            return new ActionCommand(list);
        }
        return null;
       
    }

    public void execute(GameModel model, GameView view){
        if(listActions != null){
            for(Action a : listActions.getActions()){
                model.addAction(a);
            }
        }
        model.update();
        view.showGame();
    }

}
