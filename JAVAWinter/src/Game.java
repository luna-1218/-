//2026.01.06
abstract class Unit{
    int x,y;
    void stop(){}
    abstract void move(int x,int y);
}
class Marine extends Unit{
    void move(int x,int y){
        System.out.println("Marine[x="+x+",y="+y+"]");
    }
    void stimPack(){}
}
class Tank extends Unit{
    void move(int x,int y){
        System.out.println("Tank[x="+x+",y="+y+"]");
    }
    void changeMode(){}
}
class DropShip extends Unit{
    void move(int x,int y){
        System.out.println("DropShip[x="+x+",y="+y+"]");
    }
    void load(){}
    void unload(){}
}
public class Game {
    public static void main(String[] args) {
        Unit[]group = new Unit[3];
        group[0]=new Marine();
        group[1]=new Tank();
        group[2]=new DropShip();

        //Unit[]group = {new Marine(),new Tank(),new DropShip()};

        for(int i=0;i<group.length;i++)
            group[i].move(100,200);

        //group[0].move(100,200)
        //group[1].move(100,200)
        //group[2].move(100,200)
    }
}
