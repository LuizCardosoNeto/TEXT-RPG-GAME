package code.combat;
import code.characters.*;
import java.util.Scanner;

public class Battle
{
    private PlayerCharacter player;
    private BaseEnemy enemy;
    private Scanner scanner;
    private int turn;

    //Constructor Method
    public Battle(PlayerCharacter player, BaseEnemy enemy)
    {
        this.player = player;
        this.enemy = enemy;
        this.scanner = new Scanner(System.in);
        this.turn = 1;
    }

    public CombatResult Start()
    {
        System.out.println("\n   COMBATE INICIADO!   \n"+player.getName()+" .VS. "+enemy.getName());
        while(player.IsAlive()==true && enemy.IsAlive()==true)
        {
            System.out.println("---TURNO: "+ turn"---");
            PrintStatus();

            //player turn
            player.defending(false);
            escaped = HandlePlayerTurn();
            if(escaped == true)
            {
                System.out.println("Fuga bem sucedida!");
                return CombatResult.ESCAPED;
            }
            if(enemy.isAlive() == false)
            {
                System.out.println(enemy.getName() + " foi Derrotado!");
                System.out.println(player.getName() + " VENCEU! Parabens!");
                return CombatResult.VICTORY;
            }
            enemy.defending(false);
            handleEnemyTurn()
            if(player.isAlive() == false)
            {
                System.out.println(player.getName() + "foi derrotado!");
                return CombatResult.DEFEAT;
            }
            turn++;
        }
    }
    private void PrintStatus()
    {
        System.out.printf("\n %s: HP:%d/%d | EP: %d/%d",
        player.getName(), player.getHp(), player.getMaxHp(), player.getEp(), player.getMaxEp());
        System.out.printf("\n %s: HP:%d/%d | EP: %d/%d",
        enemy.getName(), enemy.getHp(), enemy.getMaxHp(), enemy.getEp(), enemy.getMaxEp())
    }
    private boolean HandlePlayerTurn()
    {
        System.out.println("Escolha sua ação!");
        System.out.println("[1]Atacar   [2]Defender%n[3]Usar Habilidade  [4]Usar Item%n[5]Fugir");
        int option = readInt();
        switch (option)
        {
            case 1:
                player.attack(enemy);
                return false;
            case 2:
                player.defending(true);
                System.out.println(player.getName()+" Assume uma postura defensiva...")
                return false;
            case 3:
                if(HandleSkillMenu()) return false;
                break;
            case 4:
                if(HandleItemMenu()) return false;
                break;
            case 5:
                if(math.random()>0.5)
                {
                    Sistem.out.println("Você fugiu!");
                    return true;
                }
                else
                {
                    Sistem.out.println("A fuga falhou!");
                    return false;
                }
            default:
                Sistem.out.println("Opção invalida!");

        }
    }
    private void handleEnemyTurn()
    {
        if(enemy.getHp >= enemy.getMaxHp && math.random <= 0.25)
        {
            enemy.defending(true);
        }
        else
        {
            enemy.attack(player);
        }
    }
    private boolean handleSkillMenu() 
    {
        //do something
    }
    private boolean handleItemMenu() 
    {
        //do something
    }
    private int readInt()
    {
        //do something
    }
}