package com.smartbudget.controller;
import com.smartbudget.ai.AIService;
import com.smartbudget.dto.AIDtos.*;
import com.smartbudget.entity.User;
import com.smartbudget.service.*;
import com.smartbudget.speech.SpeechService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;
@RestController
@RequestMapping("/api/voice")
@RequiredArgsConstructor
public class VoiceController {
 private final SpeechService speech;
 private final AIService ai;
 private final TransactionService transactions;
 private final CategoryService categories;

 @PostMapping("/transaction")
 public VoiceResponse transaction(@AuthenticationPrincipal User u, @RequestParam MultipartFile audio) throws Exception {
  if (audio.isEmpty()) throw new IllegalArgumentException("Arquivo de áudio vazio.");
  Path dir = Path.of("uploads/audio");
  Files.createDirectories(dir);
  String safe = Path.of(audio.getOriginalFilename() == null ? "audio.bin" : audio.getOriginalFilename()).getFileName().toString();
  Path path = dir.resolve(System.currentTimeMillis() + "-" + safe);
  audio.transferTo(path);
  try {
   String text = speech.transcribe(path);
   var c = ai.interpret(text);
   if ("CREATE_TRANSACTION".equals(c.intent())) transactions.fromAI(u.getId(), c, categories);
   return new VoiceResponse(text, new AIResponse("Áudio processado.", c));
  } finally {
   Files.deleteIfExists(path);
  }
 }
}
