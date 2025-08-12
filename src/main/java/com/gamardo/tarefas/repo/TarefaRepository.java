package com.gamardo.tarefas.repo;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TarefaRepository {

    private final MongoCollection<Document> col;

    public TarefaRepository(MongoCollection<Document> col) {
        this.col = col;
    }

    public List<Document> listar() {
        List<Document> out = new ArrayList<>();
        col.find().sort(Sorts.descending("creadoEn")).into(out);
        return out;
    }

    public void adicionar(String titulo, String descripcion) {
        Document d = new Document()
                .append("titulo", titulo)
                .append("descripcion", descripcion)
                .append("concluida", false)
                .append("creadoEn", new Date());
        col.insertOne(d);
    }

    public boolean marcarConcluida(String id) {
        var res = col.updateOne(Filters.eq("_id", toObjectId(id)), Updates.set("concluida", true));
        return res.getMatchedCount() > 0;
    }

    public boolean excluir(String id) {
        var res = col.deleteOne(Filters.eq("_id", toObjectId(id)));
        return res.getDeletedCount() > 0;
    }

    public long excluirTodas() {
        return col.deleteMany(new Document()).getDeletedCount();
    }

    private ObjectId toObjectId(String id) {
        try {
            return new ObjectId(id);
        } catch (Exception e) {
            throw new IllegalArgumentException("ID inválido (use el _id mostrado al listar).");
        }
    }
}
