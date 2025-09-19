package br.com.cotiinformatica.components;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.cotiinformatica.dtos.ClienteResponse;

@Component
public class RabbitMQConsumerComponent {

	@Autowired JavaMailSender javaMailSender;
	@Autowired ObjectMapper objectMapper;
	
	/*
	 * Método para ler e processar cada cliente contido na fila
	 * de modo a enviar um email de boas vindas.
	 */
	@RabbitListener(queues = "clientes")
	public void consume(@Payload String cliente) {
		try {
			//ler e deserializar os dados de cada cliente contido na fila
			//transformar de JSON para objeto (Classe Java)
			var registro = objectMapper.readValue(cliente, ClienteResponse.class);
			
			//construindo o email para o cliente
			var message = javaMailSender.createMimeMessage();
			var helper = new MimeMessageHelper(message, true, "UTF-8");
			
			helper.setTo(registro.getEmail()); //Destinatário
			helper.setSubject("Olá " + registro.getNome() + ", seja bem vindo ao sistema!"); //Assunto
			helper.setText("""
					<h2>Parabéns! Seu registro foi realizado com sucesso no sistema.</h2>
					<p>Att,</p>
					<p>João Gabriel</p>
					""");//ler e deserializar os dados de cada cliente contido na fila
			//enviando a mensagem
			javaMailSender.send(message);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
