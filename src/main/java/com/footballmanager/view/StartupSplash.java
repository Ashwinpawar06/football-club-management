package com.footballmanager.view;

import java.util.List;

import com.footballmanager.util.NavigationManager;

import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

/** Two-page startup onboarding shown before the login screen. */
public final class StartupSplash {
    private final Runnable onFinished;
    private final StackPane pageHost = new StackPane();
    private final HBox indicators = new HBox(8);
    private final Button back = new Button("Back");
    private final Button next = new Button("Next");
    private final List<Slide> slides = List.of(
            new Slide(
                    "ONE CLUB. ONE SYSTEM.",
                    "Run your entire sports club\nfrom one beautiful workspace.",
                    "Players, coaches, teams, memberships and grounds stay connected—so every role works with the same live information.",
                    "01",
                    "CLUB"),
            new Slide(
                    "FROM DATA TO DECISIONS.",
                    "Track every match, payment\nand performance moment.",
                    "Live dashboards turn attendance, fees, tournaments and results into clear actions for administrators, coaches and players.",
                    "02",
                    "LIVE"));
    private int index;

    public StartupSplash(Runnable onFinished) {
        this.onFinished = onFinished;
    }

    public Scene getScene() {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("splash-root");

        Label logoMark = new Label("CF");
        logoMark.getStyleClass().add("splash-logo-mark");
        Label brand = new Label("ClubFlow");
        brand.getStyleClass().add("splash-brand");
        HBox logo = new HBox(11, logoMark, brand);
        logo.setAlignment(Pos.CENTER_LEFT);

        Button skip = new Button("Skip");
        skip.getStyleClass().add("splash-skip");
        skip.setOnAction(event -> finish());
        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);
        HBox top = new HBox(logo, topSpacer, skip);
        top.setAlignment(Pos.CENTER_LEFT);
        top.setPadding(new Insets(28, 42, 18, 42));
        root.setTop(top);

        root.setCenter(pageHost);

        back.getStyleClass().add("splash-back-button");
        next.getStyleClass().add("splash-next-button");
        back.setOnAction(event -> showPage(index - 1));
        next.setOnAction(event -> {
            if (index == slides.size() - 1) finish();
            else showPage(index + 1);
        });
        Region footerSpacer = new Region();
        HBox.setHgrow(footerSpacer, Priority.ALWAYS);
        HBox footer = new HBox(18, indicators, footerSpacer, back, next);
        footer.setAlignment(Pos.CENTER_LEFT);
        footer.setPadding(new Insets(18, 42, 32, 42));
        root.setBottom(footer);

        showPage(0);
        Scene scene = new Scene(root, NavigationManager.WINDOW_WIDTH, NavigationManager.WINDOW_HEIGHT);
        NavigationManager.getInstance().applyGlobalStyles(scene);
        return scene;
    }

    private void showPage(int requestedIndex) {
        index = Math.max(0, Math.min(requestedIndex, slides.size() - 1));
        Node page = createPage(slides.get(index), index);
        page.setOpacity(0);
        pageHost.getChildren().setAll(page);
        FadeTransition fade = new FadeTransition(Duration.millis(320), page);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();

        indicators.getChildren().clear();
        for (int i = 0; i < slides.size(); i++) {
            Region dot = new Region();
            dot.getStyleClass().add(i == index ? "splash-dot-active" : "splash-dot");
            indicators.getChildren().add(dot);
        }
        back.setVisible(index > 0);
        back.setManaged(index > 0);
        next.setText(index == slides.size() - 1 ? "Get Started" : "Next");
    }

    private Node createPage(Slide slide, int pageNumber) {
        Label eyebrow = new Label(slide.eyebrow());
        eyebrow.getStyleClass().add("splash-eyebrow");
        Label title = new Label(slide.title());
        title.getStyleClass().add("splash-title");
        Label description = new Label(slide.description());
        description.setWrapText(true);
        description.getStyleClass().add("splash-description");

        HBox featureOne = feature(pageNumber == 0 ? "PLAYERS" : "MATCHES",
                pageNumber == 0 ? "Profiles & memberships" : "Fixtures & results");
        HBox featureTwo = feature(pageNumber == 0 ? "TEAMS" : "FINANCE",
                pageNumber == 0 ? "Coaches & squads" : "Fees & expenses");
        VBox copy = new VBox(22, eyebrow, title, description, new HBox(14, featureOne, featureTwo));
        copy.setAlignment(Pos.CENTER_LEFT);
        copy.setMaxWidth(620);

        StackPane visual = createVisual(slide, pageNumber);
        HBox page = new HBox(72, copy, visual);
        page.setAlignment(Pos.CENTER);
        page.setPadding(new Insets(20, 74, 22, 74));
        HBox.setHgrow(copy, Priority.ALWAYS);
        HBox.setHgrow(visual, Priority.ALWAYS);
        return page;
    }

    private StackPane createVisual(Slide slide, int pageNumber) {
        Circle halo = new Circle(235);
        halo.getStyleClass().add(pageNumber == 0 ? "splash-halo-orange" : "splash-halo-green");
        Rectangle panel = new Rectangle(410, 480);
        panel.setArcWidth(56);
        panel.setArcHeight(56);
        panel.getStyleClass().add("splash-visual-panel");

        Label number = new Label(slide.number());
        number.getStyleClass().add("splash-number");
        Label badge = new Label(slide.badge());
        badge.getStyleClass().add("splash-visual-badge");
        Label icon = new Label(pageNumber == 0 ? "⚽" : "↗");
        icon.getStyleClass().add("splash-visual-icon");
        Label caption = new Label(pageNumber == 0
                ? "Everything your club needs.\nAlways in sync."
                : "See progress clearly.\nAct with confidence.");
        caption.getStyleClass().add("splash-visual-caption");
        VBox content = new VBox(26, badge, icon, caption, number);
        content.setAlignment(Pos.CENTER);
        StackPane visual = new StackPane(halo, panel, content);
        visual.setMinSize(520, 560);
        visual.setMaxSize(560, 600);
        return visual;
    }

    private HBox feature(String title, String subtitle) {
        Label mark = new Label("✓");
        mark.getStyleClass().add("splash-feature-mark");
        Label heading = new Label(title);
        heading.getStyleClass().add("splash-feature-title");
        Label text = new Label(subtitle);
        text.getStyleClass().add("splash-feature-text");
        HBox feature = new HBox(10, mark, new VBox(2, heading, text));
        feature.setAlignment(Pos.CENTER_LEFT);
        feature.getStyleClass().add("splash-feature");
        return feature;
    }

    private void finish() {
        onFinished.run();
    }

    private record Slide(String eyebrow, String title, String description, String number, String badge) { }
}
