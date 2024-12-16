package Controller.Commands;

import Model.Player;

public class PayRentCommand implements Command {
    private final Player player;
    private final Player player1;
    private final int rent;

    public PayRentCommand(Player player, Player player1, int rent) {
        this.player = player;
        this.player1 = player1;
        this.rent = rent;
    }
    /*
    public void execute() {
        player.withdraw(rent);
        player1.deposit(rent);
    }

    public String getDescription() {
        return player.payRentDescription(rent) + "\n" + player1.receiveRentDescription(rent);
    }
     */

}

