import java.util.*;

interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Оплата банковской картой на сумму: " + amount + "₸");
    }
}

class PayPalPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Оплата через PayPal на сумму: " + amount + "₸");
    }
}

class CryptoPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Оплата криптовалютой на сумму: " + amount + "₸");
    }
}

class PaymentContext {
    private PaymentStrategy strategy;
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }
    public void executePayment(double amount) {
        if (strategy == null) {
            System.out.println("Стратегия оплаты не выбрана!");
        } else {
            strategy.pay(amount);
        }
    }
}

interface Observer {
    void update(String currency, double rate);
}

interface Subject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String currency, double rate);
}

class CurrencyExchange implements Subject {
    private Map<String, Double> rates = new HashMap<>();
    private List<Observer> observers = new ArrayList<>();
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    public void notifyObservers(String currency, double rate) {
        for (Observer observer : observers) {
            observer.update(currency, rate);
        }
    }
    public void setRate(String currency, double rate) {
        rates.put(currency, rate);
        System.out.println("Изменение курса: " + currency + " = " + rate);
        notifyObservers(currency, rate);
    }
}

class Trader implements Observer {
    private String name;
    public Trader(String name) {
        this.name = name;
    }
    public void update(String currency, double rate) {
        System.out.println(name + " получил обновление: " + currency + " = " + rate);
    }
}

class MobileApp implements Observer {
    private String appName;
    public MobileApp(String appName) {
        this.appName = appName;
    }
    public void update(String currency, double rate) {
        System.out.println(appName + " показывает новый курс: " + currency + " = " + rate);
    }
}

class AlertSystem implements Observer {
    public void update(String currency, double rate) {
        if (rate > 500) {
            System.out.println("⚠ Высокий курс " + currency + ": " + rate);
        } else {
            System.out.println("Курс " + currency + " в норме: " + rate);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PaymentContext context = new PaymentContext();
        System.out.println("Выберите способ оплаты: 1 - Карта, 2 - PayPal, 3 - Криптовалюта");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1 -> context.setPaymentStrategy(new CreditCardPayment());
            case 2 -> context.setPaymentStrategy(new PayPalPayment());
            case 3 -> context.setPaymentStrategy(new CryptoPayment());
            default -> System.out.println("Неверный выбор!");
        }
        System.out.println("Введите сумму:");
        double amount = scanner.nextDouble();
        context.executePayment(amount);

        CurrencyExchange exchange = new CurrencyExchange();
        Trader trader = new Trader("Трейдер Алексей");
        MobileApp app = new MobileApp("Мобильное приложение");
        AlertSystem alert = new AlertSystem();
        exchange.registerObserver(trader);
        exchange.registerObserver(app);
        exchange.registerObserver(alert);
        exchange.setRate("USD", 470.5);
        exchange.setRate("EUR", 512.3);
        exchange.removeObserver(app);
        exchange.setRate("USD", 530.0);
    }
}