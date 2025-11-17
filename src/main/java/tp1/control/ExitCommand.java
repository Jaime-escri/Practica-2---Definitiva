package tp1.control;

import tp1.view.GameView;
import tp1.logic.GameModel;

public class ExitCommand extends NoParamsCommand {

    public ExitCommand() {
        super("exit", "e", "exit", "finaliza la ejecución del juego");
    }

    @Override
    public void execute(GameModel model, GameView view) {
        model.setFinish();
    }
    
    public Command parse(String[] words){
        if(matchCommand(words[0])){
            return new ExitCommand();
        }
        return null;
    }


}