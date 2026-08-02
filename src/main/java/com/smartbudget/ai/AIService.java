package com.smartbudget.ai;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartbudget.dto.AIDtos.ParsedCommand;
import com.smartbudget.enums.TransactionType;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.regex.*;
@Service
public class AIService {
 private final ObjectProvider<ChatClient.Builder> builders;
 private final ObjectMapper mapper;
 @Value("${app.ai.enabled:false}")
 private boolean enabled;
 public AIService(ObjectProvider<ChatClient.Builder> builders,ObjectMapper mapper){
  this.builders=builders;
  this.mapper=mapper;
  }

  public ParsedCommand interpret(String text){
  if(enabled){
   try{
    var b=builders.getIfAvailable();
    if(b!=null){
     String system="Você é um agente financeiro. Responda SOMENTE JSON com os campos intent,amount,description,type,category,date. " +
             "intent deve ser CREATE_TRANSACTION, CONSULT_BALANCE, CONSULT_MONTH, CONSULT_CATEGORY," +
             " CREATE_BUDGET ou UNKNOWN. type deve ser INCOME, EXPENSE ou null. date em YYYY-MM-DD.";
     String json=b.build().prompt().system(system).user(text).call().content();
     return mapper.readValue(json.replace("```json","").replace("```","").trim(),ParsedCommand.class);}
    }catch(Exception ignored){
   }
  }
  return fallback(text);
 }

 private ParsedCommand fallback(String text){
  String l=text.toLowerCase(); Matcher m=Pattern.compile("(\\d+[\\.,]?\\d*)\\s*(?:reais|r\\$)?").matcher(l);
  BigDecimal amount=m.find()?new BigDecimal(m.group(1).replace(",",".")):null;
  TransactionType type=l.matches(".*(recebi|salário|salario|receita).*")?TransactionType.INCOME:
   l.matches(".*(gastei|gasto|paguei|despesa).*")?TransactionType.EXPENSE:null;
  String cat=l.contains("supermercado")?"Supermercado":l.contains("alimentação")||l.contains("alimentacao")?"Alimentação":l.contains("transporte")?"Transporte":null;
  String intent=type!=null?"CREATE_TRANSACTION":l.contains("quanto")||l.contains("mostrar")?"CONSULT_MONTH":"UNKNOWN";
  return new ParsedCommand(intent,amount,text,type,cat,LocalDate.now());
 }
}
