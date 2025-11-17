package tp1.control;

import tp1.view.GameView;
import tp1.view.Messages;
import tp1.logic.Action;
import tp1.logic.GameModel;

/**
 *  Accepts user input and coordinates the game execution logic
 */
public class Controller {

	private GameModel model;
	private GameView view;
	

	public Controller(GameModel model, GameView view) {
		this.model = model;
		this.view = view;
	}

	public void run() {
		view.showWelcome();
		view.showGame();

		
		while(!model.isFinished()){
			String[] words = view.getPrompt();
			Command command = CommandGenerator.parse(words);

			if(command != null){
				command.execute(model, view);
			}else{
				view.showError(Messages.UNKNOWN_COMMAND.formatted(String.join(" ", words)));
			}
		}
		view.showEndMessage();
	}
	
}

