package tp1.control;

import tp1.view.GameView;
import tp1.logic.GameModel;

public interface Command {
    public abstract void execute(GameModel model, GameView view);
    public Command parse(String[] words);
    public String helpText();
}
