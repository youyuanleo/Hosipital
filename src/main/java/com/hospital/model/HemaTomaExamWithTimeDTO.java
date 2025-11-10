package com.hospital.model;

import com.hospital.DO.HemaTomaExamDTO;

import java.time.LocalDateTime;

public class HemaTomaExamWithTimeDTO {
    private String examId;
    private LocalDateTime examTime;  // 新增的检查时间字段
    private Double hmVolume;
    private Double hmAcaRRatio;
    private Double hmMcaRRatio;
    private Double hmPcaRRatio;
    private Double hmPonsMedullaRRatio;
    private Double hmCerebellumRRatio;
    private Double hmAcaLRatio;
    private Double hmMcaLRatio;
    private Double hmPcaLRatio;
    private Double hmPonsMedullaLRatio;
    private Double hmCerebellumLRatio;

    public HemaTomaExamWithTimeDTO(HemaTomaExamDTO original, LocalDateTime examTime) {
        this.examId = original.getExamId();
        this.examTime = examTime;
        this.hmVolume = original.getHmVolume();
        this.hmAcaRRatio = original.getHmAcaRRatio();
        this.hmMcaRRatio = original.getHmMcaRRatio();
        this.hmPcaRRatio = original.getHmPcaRRatio();
        this.hmPonsMedullaRRatio = original.getHmPonsMedullaRRatio();
        this.hmCerebellumRRatio = original.getHmCerebellumRRatio();
        this.hmAcaLRatio = original.getHmAcaLRatio();
        this.hmMcaLRatio = original.getHmMcaLRatio();
        this.hmPcaLRatio = original.getHmPcaLRatio();
        this.hmPonsMedullaLRatio = original.getHmPonsMedullaLRatio();
        this.hmCerebellumLRatio = original.getHmCerebellumLRatio();
    }

    public String getExamId() {
        return examId;
    }

    public void setExamId(String examId) {
        this.examId = examId;
    }

    public LocalDateTime getExamTime() {
        return examTime;
    }

    public void setExamTime(LocalDateTime examTime) {
        this.examTime = examTime;
    }

    public Double getHmVolume() {
        return hmVolume;
    }

    public void setHmVolume(Double hmVolume) {
        this.hmVolume = hmVolume;
    }

    public Double getHmAcaRRatio() {
        return hmAcaRRatio;
    }

    public void setHmAcaRRatio(Double hmAcaRRatio) {
        this.hmAcaRRatio = hmAcaRRatio;
    }

    public Double getHmMcaRRatio() {
        return hmMcaRRatio;
    }

    public void setHmMcaRRatio(Double hmMcaRRatio) {
        this.hmMcaRRatio = hmMcaRRatio;
    }

    public Double getHmPcaRRatio() {
        return hmPcaRRatio;
    }

    public void setHmPcaRRatio(Double hmPcaRRatio) {
        this.hmPcaRRatio = hmPcaRRatio;
    }

    public Double getHmPonsMedullaRRatio() {
        return hmPonsMedullaRRatio;
    }

    public void setHmPonsMedullaRRatio(Double hmPonsMedullaRRatio) {
        this.hmPonsMedullaRRatio = hmPonsMedullaRRatio;
    }

    public Double getHmCerebellumRRatio() {
        return hmCerebellumRRatio;
    }

    public void setHmCerebellumRRatio(Double hmCerebellumRRatio) {
        this.hmCerebellumRRatio = hmCerebellumRRatio;
    }

    public Double getHmAcaLRatio() {
        return hmAcaLRatio;
    }

    public void setHmAcaLRatio(Double hmAcaLRatio) {
        this.hmAcaLRatio = hmAcaLRatio;
    }

    public Double getHmMcaLRatio() {
        return hmMcaLRatio;
    }

    public void setHmMcaLRatio(Double hmMcaLRatio) {
        this.hmMcaLRatio = hmMcaLRatio;
    }

    public Double getHmPcaLRatio() {
        return hmPcaLRatio;
    }

    public void setHmPcaLRatio(Double hmPcaLRatio) {
        this.hmPcaLRatio = hmPcaLRatio;
    }

    public Double getHmPonsMedullaLRatio() {
        return hmPonsMedullaLRatio;
    }

    public void setHmPonsMedullaLRatio(Double hmPonsMedullaLRatio) {
        this.hmPonsMedullaLRatio = hmPonsMedullaLRatio;
    }

    public Double getHmCerebellumLRatio() {
        return hmCerebellumLRatio;
    }

    public void setHmCerebellumLRatio(Double hmCerebellumLRatio) {
        this.hmCerebellumLRatio = hmCerebellumLRatio;
    }
}
