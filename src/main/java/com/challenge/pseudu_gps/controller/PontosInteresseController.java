package com.challenge.pseudu_gps.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.challenge.pseudu_gps.model.PonstosInteresseDto;
import com.challenge.pseudu_gps.model.PontosInteresse;
import com.challenge.pseudu_gps.repository.PontosInteresseRepository;
@RestController
@RequestMapping("/pontos-interesse")
public class PontosInteresseController {
    @Autowired
    private PontosInteresseRepository repository;

    @PostMapping
    public ResponseEntity<Void> criarPontoDeInteresse(@RequestBody PonstosInteresseDto body){
        repository.save(new PontosInteresse(body.nome(), body.x(), body.y()));
        return ResponseEntity.ok().build();
    }

    @GetMapping("/listar/pontos-interesse")
    public ResponseEntity<List<PontosInteresse>> listarPontosDeInteresse(){
        List<PontosInteresse> listarInteresse = repository.findAll();
        return ResponseEntity.ok(listarInteresse);
    }

    @GetMapping("/listar/pontos-proximos")
    public ResponseEntity<List<PontosInteresse>> listarPontosProximos(@RequestParam("x") long x, @RequestParam("y") long y, @RequestParam("dmax") long dmax){
        long xMin = x - dmax;
        long xMax = x + dmax;
        long yMin = y - dmax;
        long yMax = y + dmax;

        List<PontosInteresse> pontosProximos = repository.findPontosProximos(xMin, xMax, yMin, yMax)
        .stream()
        .filter(p -> distanciaEuclidiana(x,y, p.getX(), p.getY()) <= dmax)
        .toList();
       
        return ResponseEntity.ok(pontosProximos);
    }

    public double distanciaEuclidiana(long x1, long y1, long x2, long y2){
        return Math.hypot(x2 - x1, y2 - y1);
    }
}
