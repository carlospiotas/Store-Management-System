import * as amqp from 'amqplib/callback_api';

export function setupRabbitMQ(): void {
    amqp.connect('amqp://localhost', function (error0, connection) {
        if (error0) {
            throw error0;
        }

        connection.createChannel(function (error1, channel) {
            if (error1) {
                throw error1;
            }

            const queue = 'queue_test';
            const exchange = 'exchange_test';
            const routingKey = 'routing_key_test';

            channel.assertExchange('post_exchange', 'fanout', { durable: false });

            channel.assertQueue('product_queue', { durable: false });
            channel.bindQueue('product_queue', 'post_exchange', '');
            
            // Módulo Reviews
            channel.assertQueue('review_queue', { durable: false });
            channel.bindQueue('review_queue', 'post_exchange', '');
            
            // Módulo Votes
            channel.assertQueue('votes_queue', { durable: false });
            channel.bindQueue('votes_queue', 'post_exchange', '');

            channel.bindQueue(queue, exchange, routingKey);

            console.log('RabbitMQ setup complete.');
        });
    });
}