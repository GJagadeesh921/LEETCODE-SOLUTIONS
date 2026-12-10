# Read from the file file.txt and print its transposed content to stdout.
awk '
{
    for (i = 1; i <= NF; i++) {
        col[i] = (NR == 1) ? $i : col[i] " " $i
    }
    cols = NF
}
END {
    for (i = 1; i <= cols; i++) {
        print col[i]
    }
}
' file.txt