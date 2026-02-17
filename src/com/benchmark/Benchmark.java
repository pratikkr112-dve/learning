package com.benchmark;  // <--- ADDED THIS LINE

import com.fasterxml.jackson.databind.ObjectMapper;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@State(Scope.Thread)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@Fork(1)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
public class Benchmark {

    // --- DATA MODELS ---
    static class UserData {
        public String id;
        public String name;
        public List<String> tags = new ArrayList<>();
        public boolean active;

        public UserData() {}
        public UserData(String id, String name, int tagCount) {
            this.id = id;
            this.name = name;
            this.active = true;
            for(int i=0; i<tagCount; i++) this.tags.add("TAG_" + i);
        }
    }

    private ObjectMapper mapper;
    private byte[] smallJson;
    private byte[] smallBinary;
    private byte[] largeJson;
    private byte[] largeBinary;

    @Setup
    public void setup() throws IOException {
        mapper = new ObjectMapper();

        // 1. SMALL PAYLOAD
        UserData smallObj = new UserData(UUID.randomUUID().toString(), "Pratik", 2);
        smallJson = mapper.writeValueAsBytes(smallObj);
        smallBinary = toBinary(smallObj);

        // 2. LARGE PAYLOAD
        UserData largeObj = new UserData(UUID.randomUUID().toString(), "Big Data User", 500);
        largeJson = mapper.writeValueAsBytes(largeObj);
        largeBinary = toBinary(largeObj);
    }

    private byte[] toBinary(UserData obj) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        DataOutputStream dos = new DataOutputStream(bos);
        dos.writeUTF(obj.id);
        dos.writeUTF(obj.name);
        dos.writeBoolean(obj.active);
        dos.writeInt(obj.tags.size());
        for (String t : obj.tags) dos.writeUTF(t);
        return bos.toByteArray();
    }

    @org.openjdk.jmh.annotations.Benchmark
    public void small_JSON_Parse(Blackhole bh) throws IOException {
        bh.consume(mapper.readValue(smallJson, UserData.class));
    }

    @org.openjdk.jmh.annotations.Benchmark
    public void small_Proto_Parse(Blackhole bh) throws IOException {
        ByteArrayInputStream bis = new ByteArrayInputStream(smallBinary);
        DataInputStream dis = new DataInputStream(bis);
        UserData obj = new UserData();
        obj.id = dis.readUTF();
        obj.name = dis.readUTF();
        obj.active = dis.readBoolean();
        int size = dis.readInt();
        for(int i=0; i<size; i++) obj.tags.add(dis.readUTF());
        bh.consume(obj);
    }

    @org.openjdk.jmh.annotations.Benchmark
    public void large_JSON_Parse(Blackhole bh) throws IOException {
        bh.consume(mapper.readValue(largeJson, UserData.class));
    }

    @org.openjdk.jmh.annotations.Benchmark
    public void large_Proto_Parse(Blackhole bh) throws IOException {
        ByteArrayInputStream bis = new ByteArrayInputStream(largeBinary);
        DataInputStream dis = new DataInputStream(bis);
        UserData obj = new UserData();
        obj.id = dis.readUTF();
        obj.name = dis.readUTF();
        obj.active = dis.readBoolean();
        int size = dis.readInt();
        for(int i=0; i<size; i++) obj.tags.add(dis.readUTF());
        bh.consume(obj);
    }

    public static void main(String[] args) throws Exception {
        org.openjdk.jmh.Main.main(args);
    }
}