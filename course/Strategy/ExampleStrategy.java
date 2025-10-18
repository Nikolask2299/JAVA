import java.util.HashMap;
import java.util.Map;

interface Strategy {
    int execute(int a, int b);
}

class AdditionStrategy implements Strategy {
        @Override
        public int execute(int a, int b) {
            return a + b;
        }
    }

class SubstractStrategy implements Strategy {
        @Override
        public int execute(int a, int b){
            return a - b;
        }
    }

class MultiplyStrategy implements Strategy {
        @Override
        public int execute(int a, int b) {
            return a * b;
        }
    }

    class DivisionStrategy implements Strategy {
        @Override
        public int execute(int a, int b) {
            return a / b;
        }
    }

    class ContextStrategy {
        private Strategy strat;

        private final Map<String, Strategy> mapstrat;

        public ContextStrategy() {
            mapstrat = new HashMap<>();
        }

        public void AddStrategy(String message, Strategy strat) {
            this.mapstrat.put(message, strat);
        }
        
        public void SetStrategy(String message) {
            this.strat = mapstrat.get(message);
        }

        public int executeStrategy(int a, int b) {
            return strat.execute(a, b);
        }
    }

public class ExampleStrategy {
    public static void main(String[] args) {
        ContextStrategy context = new ContextStrategy();
        context.AddStrategy("Add", new AdditionStrategy());
        context.AddStrategy("Sub", new SubstractStrategy());
        context.AddStrategy("Mul", new MultiplyStrategy());
        context.AddStrategy("Div", new DivisionStrategy());

        int a = 13231;
        int b = 43;

        context.SetStrategy("Add");
        System.err.println(context.executeStrategy(a, b));

        context.SetStrategy("Sub");
        System.err.println(context.executeStrategy(a, b));

        context.SetStrategy("Mul");
        System.err.println(context.executeStrategy(a, b));

        context.SetStrategy("Div");
        System.err.println(context.executeStrategy(a, b));

        context.SetStrategy("Add");
        System.err.println(context.executeStrategy(a, b));

        context.SetStrategy("Sub");
        System.err.println(context.executeStrategy(a, b));

        context.SetStrategy("Mul");
        System.err.println(context.executeStrategy(a, b));

        context.SetStrategy("Div");
        System.err.println(context.executeStrategy(a, b));

    }
}
