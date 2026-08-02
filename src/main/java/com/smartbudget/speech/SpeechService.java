package com.smartbudget.speech;
import org.springframework.ai.audio.transcription.TranscriptionModel;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;
import java.nio.file.Path;
@Service
public class SpeechService {
 private final ObjectProvider<TranscriptionModel> provider;
 public SpeechService(ObjectProvider<TranscriptionModel> provider){
  this.provider=provider;
 }

 public String transcribe(Path path){
  var model=provider.getIfAvailable();
  if(model==null)throw new IllegalStateException("Speech-to-Text desativado. Configure OPENAI_API_KEY e SPRING_AI_TRANSCRIPTION_MODEL=openai.");
  return model.transcribe(new FileSystemResource(path));
 }
}
