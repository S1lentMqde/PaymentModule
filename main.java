import java.util.logging.Logger;

abstract class Payment {
    protected Logger logger = Logger.getLogger(this.getClass().getName());

    public abstract void processPayment();
}

class CreditCardPayment extends Payment {
    @Override
    public void processPayment() {
        try {
            logger.info("Начало обработки оплаты кредитной картой.");
            System.out.println("Проверка данных кредитной карты...");
            System.out.println("Обработка транзакции через кредитную карту...");
            System.out.println("Подтверждение успешной оплаты кредитной картой.");
            logger.info("Оплата кредитной картой прошла успешно.");
        } catch (Exception e) {
            logger.severe("Ошибка при оплате кредитной картой: " + e.getMessage());
        }
    }
}

interface Refundable {
    void refund();
}

class PayPalPayment extends Payment implements Refundable {
    @Override
    public void processPayment() {
        try {
            logger.info("Начало обработки оплаты через PayPal.");
            System.out.println("Авторизация через PayPal...");
            System.out.println("Обработка транзакции через PayPal...");
            System.out.println("Подтверждение успешной оплаты через PayPal.");
            logger.info("Оплата через PayPal прошла успешно.");
        } catch (Exception e) {
            logger.severe("Ошибка при оплате через PayPal: " + e.getMessage());
        }
    }

    @Override
    public void refund() {
        try {
            logger.info("Начало возврата средств через PayPal.");
            System.out.println("Возврат средств на PayPal аккаунт клиента...");
            logger.info("Возврат через PayPal завершён успешно.");
        } catch (Exception e) {
            logger.severe("Ошибка при возврате через PayPal: " + e.getMessage());
        }
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        Payment creditCard = new CreditCardPayment();
        creditCard.processPayment();

        PayPalPayment paypal = new PayPalPayment();
        paypal.processPayment();
        paypal.refund();
    }
}