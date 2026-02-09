package com.trading.core.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ 訊息佇列設定
 */
@Configuration
public class RabbitMQConfig {

    // Exchange 名稱
    public static final String TRADING_EXCHANGE = "trading.exchange";

    // Queue 名稱
    public static final String ORDER_QUEUE = "trading.order.queue";
    public static final String NOTIFICATION_QUEUE = "trading.notification.queue";
    public static final String STRATEGY_QUEUE = "trading.strategy.queue";

    // Routing Key
    public static final String ORDER_ROUTING_KEY = "trading.order";
    public static final String NOTIFICATION_ROUTING_KEY = "trading.notification";
    public static final String STRATEGY_ROUTING_KEY = "trading.strategy";

    /**
     * Topic Exchange
     */
    @Bean
    public TopicExchange tradingExchange() {
        return new TopicExchange(TRADING_EXCHANGE, true, false);
    }

    /**
     * 訂單處理佇列
     */
    @Bean
    public Queue orderQueue() {
        return QueueBuilder.durable(ORDER_QUEUE)
                .withArgument("x-message-ttl", 3600000) // 訊息 TTL 1 小時
                .build();
    }

    /**
     * 通知佇列
     */
    @Bean
    public Queue notificationQueue() {
        return QueueBuilder.durable(NOTIFICATION_QUEUE)
                .build();
    }

    /**
     * 策略執行佇列
     */
    @Bean
    public Queue strategyQueue() {
        return QueueBuilder.durable(STRATEGY_QUEUE)
                .build();
    }

    /**
     * 訂單佇列綁定
     */
    @Bean
    public Binding orderBinding(Queue orderQueue, TopicExchange tradingExchange) {
        return BindingBuilder.bind(orderQueue)
                .to(tradingExchange)
                .with(ORDER_ROUTING_KEY);
    }

    /**
     * 通知佇列綁定
     */
    @Bean
    public Binding notificationBinding(Queue notificationQueue, TopicExchange tradingExchange) {
        return BindingBuilder.bind(notificationQueue)
                .to(tradingExchange)
                .with(NOTIFICATION_ROUTING_KEY);
    }

    /**
     * 策略佇列綁定
     */
    @Bean
    public Binding strategyBinding(Queue strategyQueue, TopicExchange tradingExchange) {
        return BindingBuilder.bind(strategyQueue)
                .to(tradingExchange)
                .with(STRATEGY_ROUTING_KEY);
    }

    /**
     * JSON 訊息轉換器
     */
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * RabbitTemplate 設定
     */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jsonMessageConverter());
        return template;
    }
}
