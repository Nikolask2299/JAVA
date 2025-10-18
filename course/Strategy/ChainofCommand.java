import java.util.LinkedList;

class PayWallet {
    private int wallet;

    public PayWallet(int a){
        this.wallet = a;
    }

    public int getWall() {
        return wallet;
    }

    public void setWall(int a) {
        this.wallet = a;
    }
}


interface ChainInterface {
    void execute(PayWallet wallet);
}

class AdditionMiddlware implements ChainInterface {
        @Override
        public void execute(PayWallet wallet) {
            if (wallet.getWall() > 1000) {
                System.err.println("Addition is not execute");
                return;
            }
            
            wallet.setWall(wallet.getWall() + 1000);
            System.err.println(wallet.getWall());
        }
    }

class SubstractMiddlware implements ChainInterface {
        @Override
        public void execute(PayWallet wallet){
            if (wallet.getWall() < 0) {
                System.err.println("Substract is not execute");
                return;
            }
            
            wallet.setWall(wallet.getWall() - 100);
            System.err.println(wallet.getWall());
        }
    }

class MultiplyMiddlware implements ChainInterface {
        @Override
        public void execute(PayWallet wallet) {
            if (wallet.getWall() > 10000) {
                System.err.println("Myltiply is not execute");
                return;
            }
            
            wallet.setWall(wallet.getWall() * 2);
            System.err.println(wallet.getWall());
        }
    }

class DivisionMiddlware implements ChainInterface {
        @Override
        public void execute(PayWallet wallet) {
            if (wallet.getWall() < 0) {
                System.err.println("Addition is not execute");
                return;
            }
            
            wallet.setWall(wallet.getWall() / 2);
            System.err.println(wallet.getWall());
        }
    }

class ContextChain {
    private final LinkedList<ChainInterface> liscall = new LinkedList<>();

    public void AddMiddlware(ChainInterface middl) {
        liscall.add(middl);
    }

    public void executeStrategy(PayWallet wallet) {
        for (ChainInterface call : liscall) {
            call.execute(wallet);   
        }
    }
}


public class ChainofCommand {

    public static void main(String[] args) {
        PayWallet wall = new PayWallet(10);

        ContextChain context = new ContextChain();
        context.AddMiddlware(new AdditionMiddlware());
        context.AddMiddlware(new MultiplyMiddlware());
        context.AddMiddlware(new SubstractMiddlware());
        context.AddMiddlware(new DivisionMiddlware());
        context.AddMiddlware(new MultiplyMiddlware());
        context.AddMiddlware(new SubstractMiddlware());        
        context.AddMiddlware(new AdditionMiddlware());
        context.AddMiddlware(new MultiplyMiddlware());
        context.AddMiddlware(new SubstractMiddlware());

        context.executeStrategy(wall);
    }
}
