import  { Message } from 'amqplib/callback_api'
import * as amqp from 'amqplib';
import UserController from '../controllers/userController';
import UserService from '../services/userService';

export async function receiveMessage() {
  const connection = await amqp.connect('amqp://guest:guest@rabbitmq:5672');
  const channel = await connection.createChannel();

  const exchange = 'exchange_test';


  // Declare a exchange do tipo "fanout"
  await channel.assertExchange(exchange, 'fanout', { durable: true }); 

  // Cria uma fila temporária exclusiva para esta conexão
  const { queue } = await channel.assertQueue('', { exclusive: true, durable:true });

  // Liga a fila à exchange
  await channel.bindQueue(queue, exchange, '');

  console.log(`[*] Aguardando mensagens da exchange ${exchange}. Para sair, pressione CTRL+C` );

  // Consume mensagens da fila
  channel.consume(queue, (msg) => {
    if (msg) {
      if(msg.properties.headers.sender != "user"){
        console.log(`[x] Mensagem recebida: ${msg.content.toString()}`);
      }
    }
  }, { noAck: true });
}