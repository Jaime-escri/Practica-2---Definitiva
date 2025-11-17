package tp1.control;

import tp1.view.Messages;
import tp1.view.GameView;
import tp1.logic.GameModel;

public class ResetCommand extends AbstractCommand {
    private static final String NAME = Messages.COMMAND_RESET_NAME;
    private static final String SHORTCUT = Messages.COMMAND_RESET_SHORTCUT;
    private static final String DETAILS = Messages.COMMAND_RESET_DETAILS;
    private static final String HELP = Messages.COMMAND_RESET_HELP;
    private int level;

    public ResetCommand(){
        super(NAME,SHORTCUT,DETAILS,HELP);
        this.level = 1;
    }

    private ResetCommand(int level){
        super(NAME,SHORTCUT,DETAILS,HELP);
        this.level = level;
    }

    public void execute(GameModel model, GameView view){
        model.setLevel(level);
        model.reset(level);
        view.showGame();
    }

    public Command parse(String[] words){
        
        if(words.length > 0 && matchCommand(words[0])){
            if(words.length >= 1){
                level = Integer.parseInt(words[1]);
            }
            return new ResetCommand(level);
        }

        return null;
    }
}
