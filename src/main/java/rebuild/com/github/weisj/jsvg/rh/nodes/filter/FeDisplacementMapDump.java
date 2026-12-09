package rebuild.com.github.weisj.jsvg.rh.nodes.filter;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap.class
public final class FeDisplacementMapDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", null, "com/github/weisj/jsvg/rh/nodes/filter/AbstractFilterPrimitive", null);

classWriter.visitSource("FeDisplacementMap.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/ElementCategories;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "FilterPrimitive");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/PermittedContent;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("anyOf");
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/animation/Animate;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/animation/Set;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo", "com/github/weisj/jsvg/rh/nodes/filter/Filter", "FilterInfo", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap$DisplacementOp", "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "DisplacementOp", ACC_PRIVATE | ACC_FINAL);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TAG", "Ljava/lang/String;", null, "fedisplacementmap");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "xChannelSelector", "Lcom/github/weisj/jsvg/rh/attributes/filter/ColorChannel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "yChannelSelector", "Lcom/github/weisj/jsvg/rh/attributes/filter/ColorChannel;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "scale", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "inputChannel2", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/AbstractFilterPrimitive", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tagName", "()Ljava/lang/String;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(63, label0);
methodVisitor.visitLdcInsn("fedisplacementmap");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(68, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/AbstractFilterPrimitive", "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(69, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("xChannelSelector");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/ColorChannel", "A", "Lcom/github/weisj/jsvg/rh/attributes/filter/ColorChannel;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnum", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/filter/ColorChannel");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "xChannelSelector", "Lcom/github/weisj/jsvg/rh/attributes/filter/ColorChannel;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(70, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("yChannelSelector");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/ColorChannel", "A", "Lcom/github/weisj/jsvg/rh/attributes/filter/ColorChannel;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnum", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/filter/ColorChannel");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "yChannelSelector", "Lcom/github/weisj/jsvg/rh/attributes/filter/ColorChannel;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(72, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("scale");
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getFloat", "(Ljava/lang/String;F)F", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "scale", "F");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(74, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn("in2");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel", "LastResult", "Lcom/github/weisj/jsvg/rh/attributes/filter/DefaultFilterChannel;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getFilterChannelKey", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;)Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "inputChannel2", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(75, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label6, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "layoutFilter", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(80, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "measureContext", "()Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext", "filterPrimitiveRegion", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitive;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/size/FloatInsets");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/size/FloatInsets", "<init>", "()V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/filter/LayoutBounds", "<init>", "(Ljava/awt/geom/Rectangle2D;Lcom/github/weisj/jsvg/rh/geometry/size/FloatInsets;)V", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(82, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "impl", "()Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "saveLayoutResult", "(Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(83, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("filterLayoutContext", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterLayoutContext;", null, label0, label4, 2);
methodVisitor.visitLocalVariable("layoutBounds", "Lcom/github/weisj/jsvg/rh/attributes/filter/LayoutBounds;", null, label2, label4, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "applyFilter", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "scale", "F");
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCMPL);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(88, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "impl", "()Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "noop", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(89, label3);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(91, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "impl", "()Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "inputChannel", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(92, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "inputChannel2", "Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "getChannel", "(Lcom/github/weisj/jsvg/rh/attributes/filter/FilterChannelKey;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(94, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "scale", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(DSTORE, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(95, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "scale", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(DSTORE, 7);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(96, label7);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "primitiveUnits", "()Lcom/github/weisj/jsvg/rh/attributes/UnitType;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/UnitType", "ObjectBoundingBox", "Lcom/github/weisj/jsvg/rh/attributes/UnitType;");
Label label8 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(97, label9);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "info", "()Lcom/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo", "elementBounds", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(98, label10);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "getWidth", "()D", false);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(DSTORE, 5);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(99, label11);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "getHeight", "()D", false);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(DSTORE, 7);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(102, label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 7, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "com/github/weisj/jsvg/rh/nodes/filter/Channel", "com/github/weisj/jsvg/rh/nodes/filter/Channel", Opcodes.DOUBLE, Opcodes.DOUBLE}, 0, new Object[] {});
methodVisitor.visitTypeInsn(NEW, "java/awt/image/BufferedImageFilter");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap$DisplacementOp");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(103, label12);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/filter/Channel", "pixels", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/nodes/filter/PixelProvider;", true);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterContext", "info", "()Lcom/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/Filter$FilterInfo", "tile", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap$DisplacementOp", "<init>", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap;Lcom/github/weisj/jsvg/rh/nodes/filter/PixelProvider;Ljava/awt/geom/Rectangle2D;DD)V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/image/BufferedImageFilter", "<init>", "(Ljava/awt/image/BufferedImageOp;)V", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(105, label13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "impl", "()Lcom/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/nodes/filter/Channel", "applyFilter", "(Ljava/awt/image/ImageFilter;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", true);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FilterPrimitiveBase", "saveResult", "(Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;)V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(106, label14);
methodVisitor.visitInsn(RETURN);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLocalVariable("elementBounds", "Ljava/awt/geom/Rectangle2D;", null, label10, label8, 9);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap;", null, label0, label15, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label15, 1);
methodVisitor.visitLocalVariable("filterContext", "Lcom/github/weisj/jsvg/rh/nodes/filter/FilterContext;", null, label0, label15, 2);
methodVisitor.visitLocalVariable("input", "Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", null, label4, label15, 3);
methodVisitor.visitLocalVariable("displacementInput", "Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", null, label5, label15, 4);
methodVisitor.visitLocalVariable("displacementScaleX", "D", null, label6, label15, 5);
methodVisitor.visitLocalVariable("displacementScaleY", "D", null, label7, label15, 7);
methodVisitor.visitLocalVariable("displacementFilter", "Ljava/awt/image/ImageFilter;", null, label13, label15, 9);
methodVisitor.visitMaxs(11, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC | ACC_SYNTHETIC, "access$000", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap;)Lcom/github/weisj/jsvg/rh/attributes/filter/ColorChannel;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "xChannelSelector", "Lcom/github/weisj/jsvg/rh/attributes/filter/ColorChannel;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x0", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC | ACC_SYNTHETIC, "access$100", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap;)Lcom/github/weisj/jsvg/rh/attributes/filter/ColorChannel;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap", "yChannelSelector", "Lcom/github/weisj/jsvg/rh/attributes/filter/ColorChannel;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x0", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeDisplacementMap;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
