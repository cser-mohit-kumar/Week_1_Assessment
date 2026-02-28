package week_1_assessment.task5;

public class RevenueCalculator {
    public double calculateRevenue(String tier) {
        return getBasePrice(tier);
    }
    public double calculateRevenue(String tier, String[] addons) {
        double base   = getBasePrice(tier);
        double addOns = getAddonTotal(addons);
        return base + addOns;
    }
    public double calculateRevenue(String tier, String[] addons,
                                   boolean yearly, int referrals) {

        double base         = getBasePrice(tier);
        double addonTotal   = getAddonTotal(addons);
        double subtotal     = base + addonTotal;
        System.out.println("Base = " + (int) base);
        StringBuilder addonLine = new StringBuilder("Addons = ");
        for (int i = 0; i < addons.length; i++) {
            addonLine.append((int) getAddonPrice(addons[i]));
            if (i < addons.length - 1) addonLine.append(" + ");
        }
        addonLine.append(" = ").append((int) addonTotal);
        System.out.println(addonLine);

        System.out.println("Subtotal = " + (int) subtotal);
        double discount = 0;
        if (yearly) {
            discount = subtotal * 0.15;
            System.out.println("Yearly discount = " + (int) discount);
        }

        double afterDiscount = subtotal - discount;
        System.out.println("After discount = " + (int) afterDiscount);

        double referralBonus = referrals * 500;
        System.out.println("Referrals = +" + (int) referralBonus);

        double finalRevenue = afterDiscount + referralBonus;
        System.out.println("Final Revenue = " + (int) finalRevenue);

        return finalRevenue;
    }

    private double getBasePrice(String tier) {
        switch (tier.toUpperCase()) {
            case "BASIC":      return 3000;
            case "PRO":        return 8000;
            case "ENTERPRISE": return 20000;
            default:           return 0;
        }
    }

    private double getAddonPrice(String addon) {
        switch (addon.toUpperCase()) {
            case "STORAGE":   return 2000;
            case "SUPPORT":   return 5000;
            case "AI-MODULE": return 12000;
            default:          return 0;
        }
    }

    private double getAddonTotal(String[] addons) {
        double total = 0;
        for (String addon : addons) {
            total += getAddonPrice(addon);
        }
        return total;
    }
}
