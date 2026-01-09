package main.processing.reports.visitors;

public interface Element {
    double accept(Visitor visitor);
}
