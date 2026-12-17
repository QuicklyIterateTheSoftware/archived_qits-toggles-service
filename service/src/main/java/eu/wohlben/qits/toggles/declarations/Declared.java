package eu.wohlben.qits.toggles.declarations;

import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Produces;

/**
 * <b>Every toggle there is</b>, one producer field each, collected by CDI ({@link Declarations}).
 * Adding a field here and releasing is how a toggle comes to exist; deleting it and releasing is
 * how it is retired (the startup reconcile deletes it with its rules and freezes). A consumer that
 * evaluates a toggle declares a consumer pact for {@code GET /toggles/api/toggle/<slug>/boolean},
 * which is how the retirement run knows the toggle is still used.
 */
@Dependent
public class Declared {

  /**
   * The smoke toggle: proves evaluation live, and, since no consumer's pact uses it, the
   * retirement run's removal ticket proves the retirement live too.
   */
  @Produces
  static final Toggle TOGGLES_SMOKE =
      Toggle.bool("toggles-smoke")
          .description(
              "Smoke toggle of qits-toggles itself: proves evaluation and, since no pact uses it,"
                  + " retirement live.")
          .defaultValue(false);

  /**
   * Cutover toggle for qits-maintenance-goservice (qits-4039): when true, requests are served
   * natively by the Go service; when false, requests proxy transparently to legacy Java
   * qits-maintenance.
   */
  @Produces
  static final Toggle MAINTENANCE_GO =
      Toggle.bool("maintenance-go")
          .description(
              "Routes qits-maintenance requests to qits-maintenance-goservice instead of proxying"
                  + " to legacy Java qits-maintenance (qits-4039).")
          .defaultValue(false);

  /**
   * Cutover toggle for qits-system-goservice (qits-4040): when true, requests are served natively
   * by the Go service; when false, requests proxy transparently to legacy Java qits-system.
   */
  @Produces
  static final Toggle SYSTEM_GO =
      Toggle.bool("system-go")
          .description(
              "Routes qits-system requests to qits-system-goservice instead of proxying to legacy"
                  + " Java qits-system (qits-4040).")
          .defaultValue(false);

  /**
   * Cutover toggle for qits-observability-goservice (qits-4041): when true, requests are served
   * natively by the Go service; when false, requests proxy transparently to legacy Java
   * qits-observability.
   */
  @Produces
  static final Toggle OBSERVABILITY_GO =
      Toggle.bool("observability-go")
          .description(
              "Routes qits-observability requests to qits-observability-goservice instead of"
                  + " proxying to legacy Java qits-observability (qits-4041).")
          .defaultValue(false);
}
