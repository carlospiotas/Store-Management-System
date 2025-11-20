import { Connection } from 'amqplib/callback_api'
import * as amqp from 'amqplib';

export async function sendMessage(message:string) {
    const connection = await amqp.connect('amqp://guest:guest@rabbitmq:5672');
    const channel = await connection.createChannel();

    const exchange = 'exchange_test';
    const headers = { sender: 'user' }; // Substitua 'key' e 'value' pelos seus valores desejados

    // Declare a exchange do tipo "fanout"
    await channel.assertExchange(exchange, 'fanout', { durable: true });



    // Publica a mensagem na exchange sem especificar uma fila
    channel.publish(exchange, '', Buffer.from(message), { headers });
    console.log(`[x] Mensagem enviada: ${message}`);

    setTimeout(() => {
      connection.close();
    }, 500);
  }